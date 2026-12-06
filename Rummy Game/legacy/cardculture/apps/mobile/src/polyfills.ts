// Polyfills for Android JavaScriptCore (JSC) compatibility with ES2019-ES2023 libraries (React Navigation v7, etc.)

if (typeof Object.hasOwn !== 'function') {
  Object.hasOwn = function (obj: object, prop: PropertyKey): boolean {
    return Object.prototype.hasOwnProperty.call(obj, prop);
  };
}

if (typeof Object.fromEntries !== 'function') {
  Object.fromEntries = function (entries: Iterable<readonly [PropertyKey, any]>) {
    const out: Record<PropertyKey, any> = {};
    for (const [k, v] of entries) {
      out[k] = v;
    }
    return out;
  };
}

if (!Array.prototype.at) {
  Object.defineProperty(Array.prototype, 'at', {
    value: function (n: number) {
      n = Math.trunc(n) || 0;
      if (n < 0) n += this.length;
      if (n < 0 || n >= this.length) return undefined;
      return this[n];
    },
    writable: true,
    configurable: true,
  });
}

if (!(Array.prototype as any).findLast) {
  Object.defineProperty(Array.prototype, 'findLast', {
    value: function (predicate: (val: any, idx: number, arr: any[]) => boolean, thisArg?: any) {
      for (let i = this.length - 1; i >= 0; i--) {
        if (predicate.call(thisArg, this[i], i, this)) return this[i];
      }
      return undefined;
    },
    writable: true,
    configurable: true,
  });
}

if (!(Array.prototype as any).findLastIndex) {
  Object.defineProperty(Array.prototype, 'findLastIndex', {
    value: function (predicate: (val: any, idx: number, arr: any[]) => boolean, thisArg?: any) {
      for (let i = this.length - 1; i >= 0; i--) {
        if (predicate.call(thisArg, this[i], i, this)) return i;
      }
      return -1;
    },
    writable: true,
    configurable: true,
  });
}

if (!Array.prototype.flat) {
  Object.defineProperty(Array.prototype, 'flat', {
    value: function (depth = 1) {
      const flatten = (arr: any[], d: number): any[] =>
        d > 0
          ? arr.reduce((acc, val) => acc.concat(Array.isArray(val) ? flatten(val, d - 1) : val), [])
          : arr.slice();
      return flatten(this, depth);
    },
    writable: true,
    configurable: true,
  });
}

if (!Array.prototype.flatMap) {
  Object.defineProperty(Array.prototype, 'flatMap', {
    value: function (cb: (val: any, idx: number, arr: any[]) => any, thisArg?: any) {
      return this.map(cb, thisArg).flat(1);
    },
    writable: true,
    configurable: true,
  });
}

if (!(Array.prototype as any).toSorted) {
  Object.defineProperty(Array.prototype, 'toSorted', {
    value: function (compareFn?: (a: any, b: any) => number) {
      return [...this].sort(compareFn);
    },
    writable: true,
    configurable: true,
  });
}

if (!(Array.prototype as any).toReversed) {
  Object.defineProperty(Array.prototype, 'toReversed', {
    value: function () {
      return [...this].reverse();
    },
    writable: true,
    configurable: true,
  });
}

if (!String.prototype.replaceAll) {
  Object.defineProperty(String.prototype, 'replaceAll', {
    value: function (search: string | RegExp, replacement: any) {
      if (search instanceof RegExp) {
        if (!search.global) throw new TypeError('replaceAll requires global RegExp');
        return this.replace(search, replacement);
      }
      return this.split(search).join(replacement);
    },
    writable: true,
    configurable: true,
  });
}
