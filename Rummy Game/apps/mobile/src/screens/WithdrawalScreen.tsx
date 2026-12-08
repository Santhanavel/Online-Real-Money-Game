import { showDialog } from '../components/ui/AppDialog';
import React, { useState } from 'react';
import { Pressable, ScrollView, StyleSheet, Text, TextInput, View } from 'react-native';
import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { GameIcon } from '../components/art/GameIcon';
import { BalancePill, GhostButton, GoldButton, IconBadge, Panel, Screen, ScreenHeader, UI } from '../components/ui/Premium';
import type { MainStackParamList } from '../navigation/types';
import { apiRequest } from '../services/apiClient';
import { handleStaleSession, OFFLINE_TOKEN, refreshWallet } from '../services/walletSync';
import { useAppStore, type BankAccount } from '../store/useAppStore';
import { FONTS } from '../theme/tokens';

type Props = NativeStackScreenProps<MainStackParamList, 'Withdrawal'>;

const MIN_WITHDRAW_INR = 100;
const IFSC_RE = /^[A-Z]{4}0[A-Z0-9]{6}$/;
const mask = (acct: string) => `•••• ${acct.slice(-4)}`;

function AddBankForm({ onDone }: { onDone: () => void }) {
  const addBankAccount = useAppStore(s => s.addBankAccount);
  const [holderName, setHolderName] = useState('');
  const [bankName, setBankName] = useState('');
  const [accountNumber, setAccountNumber] = useState('');
  const [confirmNumber, setConfirmNumber] = useState('');
  const [ifsc, setIfsc] = useState('');
  const [error, setError] = useState<string | null>(null);

  const save = () => {
    const acct = accountNumber.replace(/\s/g, '');
    const code = ifsc.trim().toUpperCase();
    if (holderName.trim().length < 3) return setError('Enter the account holder name.');
    if (bankName.trim().length < 2) return setError('Enter the bank name.');
    if (!/^\d{9,18}$/.test(acct)) return setError('Account number must be 9–18 digits.');
    if (acct !== confirmNumber.replace(/\s/g, '')) return setError('Account numbers do not match.');
    if (!IFSC_RE.test(code)) return setError('IFSC looks wrong (e.g. SBIN0001234).');
    addBankAccount({ holderName: holderName.trim(), bankName: bankName.trim(), accountNumber: acct, ifsc: code });
    onDone();
  };

  return (
    <View style={styles.form}>
      <View style={styles.formRow}>
        <TextInput style={styles.input} placeholder="Account holder name" placeholderTextColor="#64748B" value={holderName} onChangeText={setHolderName} />
        <TextInput style={styles.input} placeholder="Bank name" placeholderTextColor="#64748B" value={bankName} onChangeText={setBankName} />
      </View>
      <View style={styles.formRow}>
        <TextInput style={styles.input} placeholder="Account number" placeholderTextColor="#64748B" keyboardType="number-pad" secureTextEntry value={accountNumber} onChangeText={setAccountNumber} />
        <TextInput style={styles.input} placeholder="Re-enter account number" placeholderTextColor="#64748B" keyboardType="number-pad" value={confirmNumber} onChangeText={setConfirmNumber} />
      </View>
      <View style={styles.formRow}>
        <TextInput style={styles.input} placeholder="IFSC code" placeholderTextColor="#64748B" autoCapitalize="characters" maxLength={11} value={ifsc} onChangeText={setIfsc} />
        <GoldButton label="Save account" icon="check" onPress={save} style={styles.flex} />
        <GhostButton label="Cancel" onPress={onDone} />
      </View>
      {error ? <Text style={styles.errorText}>{error}</Text> : null}
    </View>
  );
}

function BankCard({ acc, selected, onPress, onRemove }: { acc: BankAccount; selected: boolean; onPress: () => void; onRemove: () => void }) {
  return (
    <Pressable onPress={onPress} style={[styles.bank, selected && styles.bankOn]}>
      <IconBadge name="bank" size={40} from={selected ? '#5BC0EB' : '#1C2B57'} to={selected ? '#1D4E89' : '#0B1530'} color="#FFFFFF" ring={selected ? '#5BC0EB' : UI.border} />
      <View style={styles.flex}>
        <Text style={styles.bankName} numberOfLines={1}>{acc.bankName}</Text>
        <Text style={styles.bankSub} numberOfLines={1}>
          {mask(acc.accountNumber)} · {acc.ifsc} · {acc.holderName}
        </Text>
      </View>
      <Pressable onPress={onRemove} hitSlop={10} style={styles.removeBtn}>
        <GameIcon name="leave" size={14} color={UI.muted} />
      </Pressable>
      <View style={[styles.radio, selected && styles.radioOn]}>
        {selected ? <GameIcon name="check" size={11} color="#0B1530" /> : null}
      </View>
    </Pressable>
  );
}

export function WithdrawalScreen({ navigation }: Props) {
  const token = useAppStore(s => s.token);
  const wallet = useAppStore(s => s.wallet);
  const bankAccounts = useAppStore(s => s.bankAccounts);
  const removeBankAccount = useAppStore(s => s.removeBankAccount);
  const debitWithdrawalPaise = useAppStore(s => s.debitWithdrawalPaise);
  const [selectedId, setSelectedId] = useState<string | null>(bankAccounts[0]?.id ?? null);
  const [adding, setAdding] = useState(bankAccounts.length === 0);
  const [amountInr, setAmountInr] = useState('');
  const [busy, setBusy] = useState(false);
  const [status, setStatus] = useState<{ ok: boolean; text: string } | null>(null);
  const availableInr = Math.floor((wallet.withdrawablePaise ?? 0) / 100);
  const selected = bankAccounts.find(b => b.id === selectedId) ?? bankAccounts[0];

  const confirmRemove = (acc: BankAccount) =>
    showDialog('Remove bank account?', `${acc.bankName} ${mask(acc.accountNumber)}`, [
      { text: 'Keep', style: 'cancel' },
      { text: 'Remove', style: 'destructive', onPress: () => removeBankAccount(acc.id) },
    ]);

  const withdraw = async () => {
    setStatus(null);
    const amt = Math.floor(Number(amountInr));
    if (!selected) return setStatus({ ok: false, text: 'Add a bank account first.' });
    if (!Number.isFinite(amt) || amt < MIN_WITHDRAW_INR) return setStatus({ ok: false, text: `Minimum withdrawal is ₹${MIN_WITHDRAW_INR}.` });
    if (amt > availableInr) return setStatus({ ok: false, text: 'You can only withdraw your winnings.' });
    setBusy(true);
    try {
      if (token && token !== OFFLINE_TOKEN) {
        await apiRequest('/wallet/withdraw', {
          method: 'POST',
          token,
          body: {
            amountPaise: amt * 100,
            payoutDestination: `bank:${selected.ifsc}:${selected.accountNumber}`,
            idempotencyKey: `mob_wd_${Date.now()}`,
          },
        });
        await refreshWallet();
      } else {
        debitWithdrawalPaise(amt * 100);
      }
      setAmountInr('');
      setStatus({ ok: true, text: `₹${amt.toLocaleString('en-IN')} on its way to ${selected.bankName} ${mask(selected.accountNumber)}` });
    } catch (err) {
      if (handleStaleSession(err)) return;
      setStatus({ ok: false, text: err instanceof Error ? err.message : 'Withdrawal failed' });
    } finally {
      setBusy(false);
    }
  };

  return (
    <Screen testID="route-Withdrawal">
      <ScreenHeader
        title="Withdraw"
        subtitle="Cash out to your bank account"
        onBack={() => navigation.goBack()}
        right={<BalancePill amountInr={availableInr.toLocaleString('en-IN')} />}
      />
      <View style={styles.row}>
        <Panel style={styles.amountPanel} glow="rgba(91,192,235,0.5)">
          <View style={styles.wdHead}>
            <Text style={styles.sectionLabel}>WITHDRAWABLE (WINNINGS)</Text>
            <Text style={styles.wdValue}>₹{availableInr.toLocaleString('en-IN')}</Text>
          </View>
          <View style={styles.amountBox}>
            <Text style={styles.rupee}>₹</Text>
            <TextInput
              style={styles.amountInput}
              keyboardType="number-pad"
              value={amountInr}
              onChangeText={t => setAmountInr(t.replace(/[^\d]/g, ''))}
              placeholder="0"
              placeholderTextColor="#3B4A6B"
            />
          </View>
          <View style={styles.quickRow}>
            {[100, 500, 1000].map(v => (
              <Pressable key={v} style={styles.quick} onPress={() => setAmountInr(String(v))}>
                <Text style={styles.quickText}>₹{v.toLocaleString('en-IN')}</Text>
              </Pressable>
            ))}
            <Pressable style={styles.quick} onPress={() => setAmountInr(String(availableInr))}>
              <Text style={[styles.quickText, { color: UI.gold }]}>All</Text>
            </Pressable>
          </View>
          <GoldButton
            label={busy ? 'Sending…' : selected ? `Withdraw to ${mask(selected.accountNumber)}` : 'Withdraw'}
            icon="bank"
            disabled={busy || !selected}
            onPress={withdraw}
          />
          {status ? (
            <View style={[styles.status, { backgroundColor: status.ok ? 'rgba(46,194,126,0.14)' : 'rgba(255,122,89,0.14)' }]}>
              <GameIcon name={status.ok ? 'check' : 'help'} size={14} color={status.ok ? UI.green : UI.coral} />
              <Text style={styles.statusText}>{status.text}</Text>
            </View>
          ) : (
            <View style={styles.hintRow}>
              <GameIcon name="shield" size={13} color={UI.muted} />
              <Text style={styles.hint}>Only winnings can be withdrawn · Min ₹{MIN_WITHDRAW_INR}</Text>
            </View>
          )}
        </Panel>

        <Panel style={styles.bankPanel}>
          <View style={styles.bankHead}>
            <Text style={styles.sectionLabel}>MY BANK ACCOUNTS ({bankAccounts.length})</Text>
            {!adding ? (
              <Pressable style={styles.addBtn} onPress={() => setAdding(true)}>
                <GameIcon name="plus" size={13} color={UI.gold} />
                <Text style={styles.addText}>Add account</Text>
              </Pressable>
            ) : null}
          </View>
          <ScrollView contentContainerStyle={styles.bankList} showsVerticalScrollIndicator={false} keyboardShouldPersistTaps="handled">
            {adding ? <AddBankForm onDone={() => setAdding(false)} /> : null}
            {bankAccounts.map(acc => (
              <BankCard
                key={acc.id}
                acc={acc}
                selected={selected?.id === acc.id}
                onPress={() => setSelectedId(acc.id)}
                onRemove={() => confirmRemove(acc)}
              />
            ))}
            {!adding && bankAccounts.length === 0 ? (
              <Text style={styles.hint}>No bank account yet. Tap “Add account”.</Text>
            ) : null}
          </ScrollView>
        </Panel>
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  flex: { flex: 1 },
  row: { flex: 1, flexDirection: 'row', gap: 14 },
  amountPanel: { width: 270, gap: 10 },
  wdHead: { flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between' },
  wdValue: { color: UI.green, fontFamily: FONTS.bold, fontSize: 16 },
  sectionLabel: { color: UI.muted, fontFamily: FONTS.semiBold, fontSize: 11, letterSpacing: 1.2 },
  amountBox: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: '#0B1530',
    borderRadius: 14,
    borderWidth: 1,
    borderColor: UI.border,
    paddingHorizontal: 14,
  },
  rupee: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 26 },
  amountInput: { flex: 1, color: UI.text, fontFamily: FONTS.bold, fontSize: 28, paddingVertical: 6, paddingHorizontal: 8 },
  quickRow: { flexDirection: 'row', gap: 6 },
  quick: {
    flex: 1,
    alignItems: 'center',
    borderRadius: 10,
    borderWidth: 1,
    borderColor: UI.border,
    backgroundColor: 'rgba(255,255,255,0.05)',
    paddingVertical: 6,
  },
  quickText: { color: UI.text, fontFamily: FONTS.bold, fontSize: 12 },
  status: { flexDirection: 'row', alignItems: 'center', gap: 6, borderRadius: 10, padding: 8 },
  statusText: { flex: 1, color: UI.text, fontFamily: FONTS.semiBold, fontSize: 11 },
  hintRow: { flexDirection: 'row', alignItems: 'center', gap: 6 },
  hint: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11 },
  bankPanel: { flex: 1, gap: 8 },
  bankHead: { flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between' },
  addBtn: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 4,
    borderWidth: 1,
    borderColor: UI.gold,
    borderRadius: 12,
    paddingHorizontal: 10,
    paddingVertical: 4,
  },
  addText: { color: UI.gold, fontFamily: FONTS.bold, fontSize: 12 },
  bankList: { gap: 8, paddingBottom: 8 },
  bank: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 10,
    borderRadius: 14,
    borderWidth: 1,
    borderColor: UI.border,
    backgroundColor: 'rgba(255,255,255,0.04)',
    padding: 10,
  },
  bankOn: { borderColor: '#5BC0EB', backgroundColor: 'rgba(91,192,235,0.10)' },
  bankName: { color: UI.text, fontFamily: FONTS.bold, fontSize: 14 },
  bankSub: { color: UI.muted, fontFamily: FONTS.medium, fontSize: 11 },
  removeBtn: { padding: 4 },
  radio: {
    width: 20,
    height: 20,
    borderRadius: 10,
    borderWidth: 1.5,
    borderColor: UI.muted,
    alignItems: 'center',
    justifyContent: 'center',
  },
  radioOn: { backgroundColor: UI.gold, borderColor: UI.gold },
  form: {
    gap: 8,
    borderRadius: 14,
    borderWidth: 1,
    borderColor: 'rgba(232,184,74,0.5)',
    backgroundColor: 'rgba(232,184,74,0.06)',
    padding: 10,
  },
  formRow: { flexDirection: 'row', gap: 8, alignItems: 'center' },
  input: {
    flex: 1,
    height: 40,
    backgroundColor: '#0B1530',
    borderRadius: 10,
    borderWidth: 1,
    borderColor: UI.border,
    color: UI.text,
    fontFamily: FONTS.semiBold,
    fontSize: 13,
    paddingHorizontal: 10,
  },
  errorText: { color: UI.coral, fontFamily: FONTS.semiBold, fontSize: 11 },
});
