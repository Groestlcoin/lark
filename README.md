# Lark

Lark is a Java library for interacting with USB hardware wallets for Groestlcoin.
The initial implementation is a port of the Groestlcoin [HWI](https://github.com/Groestlcoin/HWI) fork, but the library has since been extended to support additional functionality.

The following hardware wallets support Groestlcoin and are available through Lark:
- Coldcard
- Trezor
- Ledger
- Keepkey
- OneKey (Classic 1S and Pro)

BitBox02 and Jade are not supported for Groestlcoin and are skipped during enumeration.

## Example usage

```java
Lark lark = new Lark();
List<HardwareClient> clients = lark.enumerate();

for(HardwareClient client : clients) {
    ExtendedKey xpub = lark.getPubKeyAtPath(client.getType(), client.getPath(), "m/84'/17'/0'");
}
```