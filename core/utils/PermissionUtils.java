package com.moneyfarm.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PermissionUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/utils/PermissionUtils;", "", "<init>", "()V", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PermissionUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PermissionUtils.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\u0012\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\u0015\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/core/utils/PermissionUtils$Companion;", "", "<init>", "()V", "canAccessCamera", "", "context", "Landroid/content/Context;", "requestPermissionCamera", "", "activity", "Landroid/app/Activity;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "showRationaleForCamera", "Landroidx/appcompat/app/AlertDialog;", "canWriteExternalStorage", "requestPermissionWriteExternalStorage", "showRationaleForWriteExternalStorage", "canPostNotifications", "requestPermissionPostNotifications", "showRationaleForPostNotifications", "onDismiss", "Lkotlin/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean canAccessCamera(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0;
        }

        public final void requestPermissionCamera(Activity activity, ActivityResultLauncher<String> requestPermissionLauncher) {
            Intrinsics.checkNotNullParameter(requestPermissionLauncher, "requestPermissionLauncher");
            MfAbsPinActivity mfAbsPinActivity = activity instanceof MfAbsPinActivity ? (MfAbsPinActivity) activity : null;
            if (mfAbsPinActivity != null) {
                MfAbsPinActivity.skipPasscodeOnResume$default(mfAbsPinActivity, 0L, 1, null);
            }
            requestPermissionLauncher.launch("android.permission.CAMERA");
        }

        public final AlertDialog showRationaleForCamera(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14839getPermissionCameraDeniedAndroidTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14838getPermissionCameraDeniedAndroidMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12991getAlertActionGoToSettingsJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.core.utils.PermissionUtils$Companion$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PermissionUtils.Companion.showRationaleForCamera$lambda$0(context, dialogInterface, i);
                }
            }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showRationaleForCamera$lambda$0(Context context, DialogInterface dialogInterface, int i) {
            CommonUtils.INSTANCE.startAppDetailsSettingsActivity(context);
        }

        public final boolean canWriteExternalStorage(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Build.VERSION.SDK_INT >= 29 || ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        }

        public final void requestPermissionWriteExternalStorage(Activity activity, ActivityResultLauncher<String> requestPermissionLauncher) {
            Intrinsics.checkNotNullParameter(requestPermissionLauncher, "requestPermissionLauncher");
            MfAbsPinActivity mfAbsPinActivity = activity instanceof MfAbsPinActivity ? (MfAbsPinActivity) activity : null;
            if (mfAbsPinActivity != null) {
                MfAbsPinActivity.skipPasscodeOnResume$default(mfAbsPinActivity, 0L, 1, null);
            }
            requestPermissionLauncher.launch("android.permission.WRITE_EXTERNAL_STORAGE");
        }

        public final AlertDialog showRationaleForWriteExternalStorage(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14845getPermissionStorageDeniedAndroidTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14844getPermissionStorageDeniedAndroidMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12991getAlertActionGoToSettingsJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.core.utils.PermissionUtils$Companion$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PermissionUtils.Companion.showRationaleForWriteExternalStorage$lambda$1(context, dialogInterface, i);
                }
            }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showRationaleForWriteExternalStorage$lambda$1(Context context, DialogInterface dialogInterface, int i) {
            CommonUtils.INSTANCE.startAppDetailsSettingsActivity(context);
        }

        public final boolean canPostNotifications(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0;
        }

        public final void requestPermissionPostNotifications(Activity activity, ActivityResultLauncher<String> requestPermissionLauncher) {
            Intrinsics.checkNotNullParameter(requestPermissionLauncher, "requestPermissionLauncher");
            MfAbsPinActivity mfAbsPinActivity = activity instanceof MfAbsPinActivity ? (MfAbsPinActivity) activity : null;
            if (mfAbsPinActivity != null) {
                MfAbsPinActivity.skipPasscodeOnResume$default(mfAbsPinActivity, 0L, 1, null);
            }
            requestPermissionLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AlertDialog showRationaleForPostNotifications$default(Companion companion, Context context, Function0 function0, int i, Object obj) {
            if ((i & 2) != 0) {
                function0 = null;
            }
            return companion.showRationaleForPostNotifications(context, function0);
        }

        public final AlertDialog showRationaleForPostNotifications(final Context context, final Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(context, "context");
            AlertDialog showMessage = MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14843getPermissionNotificationsDeniedAndroidTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14842getPermissionNotificationsDeniedAndroidMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12991getAlertActionGoToSettingsJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.core.utils.PermissionUtils$Companion$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PermissionUtils.Companion.showRationaleForPostNotifications$lambda$2(context, dialogInterface, i);
                }
            }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
            if (showMessage == null) {
                return null;
            }
            showMessage.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.moneyfarm.core.utils.PermissionUtils$Companion$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    PermissionUtils.Companion.showRationaleForPostNotifications$lambda$4$lambda$3(Function0.this, dialogInterface);
                }
            });
            return showMessage;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showRationaleForPostNotifications$lambda$2(Context context, DialogInterface dialogInterface, int i) {
            CommonUtils.INSTANCE.startAppDetailsSettingsActivity(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showRationaleForPostNotifications$lambda$4$lambda$3(Function0 function0, DialogInterface dialogInterface) {
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
