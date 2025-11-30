package com.moneyfarm.composeext.permissions;

import android.app.Activity;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.LocalActivityKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* compiled from: PermissionsRequester.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"rememberPermissionsRequester", "Lcom/moneyfarm/composeext/permissions/PermissionsRequester;", "(Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/composeext/permissions/PermissionsRequester;", "compose-ext_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class PermissionsRequesterKt {
    public static final PermissionsRequester rememberPermissionsRequester(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1451213745, "C(rememberPermissionsRequester)48@1850L7,49@1910L61,52@2104L38,50@1999L149,54@2169L136:PermissionsRequester.kt#k3hycq");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1451213745, i, -1, "com.moneyfarm.composeext.permissions.rememberPermissionsRequester (PermissionsRequester.kt:47)");
        }
        ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localActivity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) consume;
        ComposerKt.sourceInformationMarkerStart(composer, 1247967564, "CC(remember):PermissionsRequester.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
            composer.updateRememberedValue(rememberedValue);
        }
        Channel channel = (Channel) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
        ComposerKt.sourceInformationMarkerStart(composer, 1247973749, "CC(remember):PermissionsRequester.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(channel);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = (Function1) new PermissionsRequesterKt$rememberPermissionsRequester$activityLauncher$1$1(channel);
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) rememberedValue2, composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, 1247975927, "CC(remember):PermissionsRequester.kt#9igjgp");
        boolean changed = composer.changed(activity) | composer.changed(rememberLauncherForActivityResult);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new PermissionsRequesterImpl(activity, rememberLauncherForActivityResult, channel);
            composer.updateRememberedValue(rememberedValue3);
        }
        PermissionsRequesterImpl permissionsRequesterImpl = (PermissionsRequesterImpl) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return permissionsRequesterImpl;
    }
}
