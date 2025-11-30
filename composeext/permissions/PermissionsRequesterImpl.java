package com.moneyfarm.composeext.permissions;

import android.app.Activity;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import com.moneyfarm.composeext.permissions.PermissionRequestResult;
import io.sentry.protocol.App;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PermissionsRequester.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012$\u0010\u0004\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b0\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/composeext/permissions/PermissionsRequesterImpl;", "Lcom/moneyfarm/composeext/permissions/PermissionsRequester;", "activity", "Landroid/app/Activity;", "activityLauncher", "Landroidx/activity/compose/ManagedActivityResultLauncher;", "", "", "", "", "activityLauncherResultChannel", "Lkotlinx/coroutines/channels/Channel;", "<init>", "(Landroid/app/Activity;Landroidx/activity/compose/ManagedActivityResultLauncher;Lkotlinx/coroutines/channels/Channel;)V", "requestPermissions", "Lcom/moneyfarm/composeext/permissions/PermissionRequestResult;", App.JsonKeys.APP_PERMISSIONS, "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compose-ext_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class PermissionsRequesterImpl implements PermissionsRequester {
    private final Activity activity;
    private final ManagedActivityResultLauncher<String[], Map<String, Boolean>> activityLauncher;
    private final Channel<Map<String, Boolean>> activityLauncherResultChannel;

    public PermissionsRequesterImpl(Activity activity, ManagedActivityResultLauncher<String[], Map<String, Boolean>> activityLauncher, Channel<Map<String, Boolean>> activityLauncherResultChannel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activityLauncher, "activityLauncher");
        Intrinsics.checkNotNullParameter(activityLauncherResultChannel, "activityLauncherResultChannel");
        this.activity = activity;
        this.activityLauncher = activityLauncher;
        this.activityLauncherResultChannel = activityLauncherResultChannel;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.composeext.permissions.PermissionsRequester
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object requestPermissions(List<String> list, Continuation<? super Map<String, ? extends PermissionRequestResult>> continuation) {
        PermissionsRequesterImpl$requestPermissions$1 permissionsRequesterImpl$requestPermissions$1;
        int i;
        Object m10887boximpl;
        if (continuation instanceof PermissionsRequesterImpl$requestPermissions$1) {
            permissionsRequesterImpl$requestPermissions$1 = (PermissionsRequesterImpl$requestPermissions$1) continuation;
            if ((permissionsRequesterImpl$requestPermissions$1.label & Integer.MIN_VALUE) != 0) {
                permissionsRequesterImpl$requestPermissions$1.label -= Integer.MIN_VALUE;
                Object obj = permissionsRequesterImpl$requestPermissions$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = permissionsRequesterImpl$requestPermissions$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    this.activityLauncher.launch(list.toArray(new String[0]));
                    Channel<Map<String, Boolean>> channel = this.activityLauncherResultChannel;
                    permissionsRequesterImpl$requestPermissions$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    permissionsRequesterImpl$requestPermissions$1.label = 1;
                    obj = channel.receive(permissionsRequesterImpl$requestPermissions$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    String str = (String) entry.getKey();
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        m10887boximpl = (PermissionRequestResult) PermissionRequestResult.Granted.INSTANCE;
                    } else {
                        m10887boximpl = PermissionRequestResult.Denied.m10887boximpl(PermissionRequestResult.Denied.m10888constructorimpl(ActivityCompat.shouldShowRequestPermissionRationale(this.activity, str)));
                    }
                    linkedHashMap.put(key, m10887boximpl);
                }
                return linkedHashMap;
            }
        }
        permissionsRequesterImpl$requestPermissions$1 = new PermissionsRequesterImpl$requestPermissions$1(this, continuation);
        Object obj2 = permissionsRequesterImpl$requestPermissions$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = permissionsRequesterImpl$requestPermissions$1.label;
        if (i != 0) {
        }
        Map map2 = (Map) obj2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
        while (r7.hasNext()) {
        }
        return linkedHashMap2;
    }
}
