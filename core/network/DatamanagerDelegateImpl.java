package com.moneyfarm.core.network;

import android.app.Activity;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.AppModuleDelegator;
import com.moneyfarm.data.network.model.MfError;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DatamanagerDelegateImpl.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/core/network/DatamanagerDelegateImpl;", "Lcom/moneyfarm/data/network/AppModuleDelegator;", "dataManager", "Lkotlin/Lazy;", "Lcom/moneyfarm/core/Datamanager;", "context", "Landroid/content/Context;", "<init>", "(Lkotlin/Lazy;Landroid/content/Context;)V", "restart", "", "notifyError", "activity", "Landroid/app/Activity;", "error", "Lcom/moneyfarm/data/network/model/MfError;", "apiVersion", "", "getApiVersion", "()Ljava/lang/String;", "clientPlatform", "getClientPlatform", "versionName", "getVersionName", "versionCode", "", "getVersionCode", "()I", "appName", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DatamanagerDelegateImpl implements AppModuleDelegator {
    public static final int $stable = 8;
    private final Context context;
    private final Lazy<Datamanager> dataManager;

    @Override // com.moneyfarm.data.network.AppModuleDelegator
    public int getVersionCode() {
        return BuildConfig.VERSION_CODE;
    }

    public DatamanagerDelegateImpl(Lazy<Datamanager> dataManager, Context context) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataManager = dataManager;
        this.context = context;
    }

    @Override // com.moneyfarm.data.network.AppModuleDelegator
    public void restart() {
        this.dataManager.getValue().restart();
    }

    @Override // com.moneyfarm.data.network.AppModuleDelegator
    public void notifyError(Activity activity, MfError error) {
        MfAlertUtils.INSTANCE.showError(activity, error);
    }

    @Override // com.moneyfarm.data.network.AppModuleDelegator
    public String getApiVersion() {
        return BuildConfig.apiVersion;
    }

    @Override // com.moneyfarm.data.network.AppModuleDelegator
    public String getClientPlatform() {
        return "Android";
    }

    @Override // com.moneyfarm.data.network.AppModuleDelegator
    public String getVersionName() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.moneyfarm.data.network.AppModuleDelegator
    public String appName() {
        String string = this.context.getString(R.string.app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
