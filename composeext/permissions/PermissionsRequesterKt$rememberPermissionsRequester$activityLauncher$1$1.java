package com.moneyfarm.composeext.permissions;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;

/* compiled from: PermissionsRequester.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
final /* synthetic */ class PermissionsRequesterKt$rememberPermissionsRequester$activityLauncher$1$1 extends AdaptedFunctionReference implements Function1<Map<String, ? extends Boolean>, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PermissionsRequesterKt$rememberPermissionsRequester$activityLauncher$1$1(Object obj) {
        super(1, obj, Channel.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 8);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Boolean> map) {
        invoke2((Map<String, Boolean>) map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Map<String, Boolean> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((Channel) this.receiver).mo9388trySendJP2dKIU(p0);
    }
}
