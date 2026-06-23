/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usbaccesscontrol;
import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinReg;
/**
 *
 * @author Orifuna
 */
public class UsbController {
   private static final String KEY =
            "SYSTEM\\CurrentControlSet\\Services\\USBSTOR";
    private static final String VALUE = "Start";

    public static void enableUsb()  { setValue(3); }
    public static void disableUsb() { setValue(4); }
    public static boolean isUsbEnabled() {
        return Advapi32Util.registryGetIntValue(
                WinReg.HKEY_LOCAL_MACHINE, KEY, VALUE) == 3;
    }
    private static void setValue(int v) {
        Advapi32Util.registrySetIntValue(
                WinReg.HKEY_LOCAL_MACHINE, KEY, VALUE, v);
    } 
}
