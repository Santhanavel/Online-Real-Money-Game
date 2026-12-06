package com.google.protobuf;

import com.google.protobuf.n0;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<MessageType extends n0> implements w0<MessageType> {
    static {
        o.b();
    }

    private MessageType c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.n()) {
            return messagetype;
        }
        InvalidProtocolBufferException invalidProtocolBufferExceptionA = d(messagetype).a();
        invalidProtocolBufferExceptionA.j(messagetype);
        throw invalidProtocolBufferExceptionA;
    }

    private UninitializedMessageException d(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).s() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.protobuf.w0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType a(h hVar, o oVar) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) f(hVar, oVar);
        c(messagetype);
        return messagetype;
    }

    public MessageType f(h hVar, o oVar) throws InvalidProtocolBufferException {
        try {
            i iVarQ = hVar.q();
            MessageType messagetypeB = b(iVarQ, oVar);
            try {
                iVarQ.a(0);
                return messagetypeB;
            } catch (InvalidProtocolBufferException e2) {
                e2.j(messagetypeB);
                throw e2;
            }
        } catch (InvalidProtocolBufferException e3) {
            throw e3;
        }
    }
}
