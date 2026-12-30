package com.sparrowwallet.lark;

public class InitializeFingerprintOperation extends EnumerateOperation {
    @Override
    public void apply(HardwareClient hardwareClient) throws DeviceException {
        try {
            hardwareClient.initializeMasterFingerprint();
            super.apply(hardwareClient);
        } catch(DeviceNotFoundException e) {
            //Unsupported device for Groestlcoin: leave it out of the enumeration rather than listing it with an error
            throw e;
        } catch(DeviceException e) {
            //Keep devices that are present but need attention (for example a locked device) in the enumeration with their error
            super.apply(hardwareClient);
            throw e;
        }
    }
}
