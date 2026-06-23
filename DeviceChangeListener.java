/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usbaccesscontrol;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.BaseTSD;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;


/**
 *
 * @author Orifuna
 */
public class DeviceChangeListener {
    private static final int DBT_DEVICEARRIVAL = 0x8000;
    private static final int DBT_DEVICEREMOVECOMPLETE = 0x8004;

    private final JFrame frame;
    private WinUser.WindowProc newProc;
    private Pointer oldWndProcPtr;
    private boolean hookInstalled = false;

    public DeviceChangeListener(JFrame frame) {
        this.frame = frame;
        installHook();
    }

    private void installHook() {
        try {
            WinDef.HWND hwnd = new WinDef.HWND();
            Pointer ptr = Native.getComponentPointer(frame);
            if (ptr == null) {
                throw new IllegalStateException("Failed to get window handle");
            }
            hwnd.setPointer(ptr);

            newProc = (WinDef.HWND hWnd, int uMsg,
                       WinDef.WPARAM wParam, WinDef.LPARAM lParam) -> {

                if (uMsg == WinUser.WM_DEVICECHANGE) {
                    if (wParam.intValue() == DBT_DEVICEARRIVAL) {
                        SwingUtilities.invokeLater(() ->
                            JOptionPane.showMessageDialog(frame,
                                "USB device plugged in!"));
                    }
                    else if (wParam.intValue() == DBT_DEVICEREMOVECOMPLETE) {
                        SwingUtilities.invokeLater(() ->
                            JOptionPane.showMessageDialog(frame,
                                "USB device removed!"));
                    }
                }

                return User32.INSTANCE.CallWindowProc(
                        oldWndProcPtr, hWnd, uMsg, wParam, lParam);
            };

            oldWndProcPtr = User32.INSTANCE.SetWindowLongPtr(hwnd, 
                WinUser.GWL_WNDPROC, (Pointer) newProc);
            
            if (oldWndProcPtr == null) {
                throw new IllegalStateException("SetWindowLongPtr failed");
            }
            
            hookInstalled = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, 
                "Failed to install device listener: " + e.getMessage());
        }
    }

    public void uninstallHook() {
        if (hookInstalled && frame.isDisplayable()) {
            try {
                WinDef.HWND hwnd = new WinDef.HWND();
                hwnd.setPointer(Native.getComponentPointer(frame));
                User32.INSTANCE.SetWindowLongPtr(
                    hwnd, 
                    WinUser.GWL_WNDPROC, 
                    oldWndProcPtr);
                hookInstalled = false;
            } catch (Exception e) {
                // Log error
            }
        }
    }

    // For proper cleanup
    @Override
    protected void finalize() throws Throwable {
        try {
            uninstallHook();
        } finally {
            super.finalize();
        }
    }
}