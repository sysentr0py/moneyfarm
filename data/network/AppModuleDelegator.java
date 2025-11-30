package com.moneyfarm.data.network;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.model.MfError;
import kotlin.Metadata;

/* compiled from: AppModuleDelegator.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\u0015\u001a\u00020\nH&R\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/network/AppModuleDelegator;", "", "restart", "", "notifyError", "activity", "Landroid/app/Activity;", "error", "Lcom/moneyfarm/data/network/model/MfError;", "apiVersion", "", "getApiVersion", "()Ljava/lang/String;", "clientPlatform", "getClientPlatform", "versionName", "getVersionName", "versionCode", "", "getVersionCode", "()I", "appName", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface AppModuleDelegator {
    String appName();

    String getApiVersion();

    String getClientPlatform();

    int getVersionCode();

    String getVersionName();

    void notifyError(Activity activity, MfError error);

    void restart();
}
