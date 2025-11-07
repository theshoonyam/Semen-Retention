package com.adityajain.semenretention;

import android.content.Intent;
import android.net.VpnService;
import android.os.ParcelFileDescriptor;
import android.util.Log;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class MyVpnService extends VpnService {

    private ParcelFileDescriptor vpnInterface;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Builder builder = new Builder();

        builder.setSession("PornBlockerVPN")
                .addAddress("10.0.0.2", 32)
                .addDnsServer("185.228.168.168"); // CleanBrowsing Family DNS

        vpnInterface = builder.establish();
        Log.d("VPN", "VPN Started");

        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        try {
            if (vpnInterface != null) vpnInterface.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Log.d("VPN", "VPN Stopped");
    }
}
