package com.moneyfarm.ds.composables;

import androidx.compose.runtime.MutableIntState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Countdown.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1", f = "Countdown.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $count$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1(MutableIntState mutableIntState, Continuation<? super ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1> continuation) {
        super(2, continuation);
        this.$count$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1(this.$count$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0025 -> B:5:0x0028). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L28
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
        L1a:
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r6 != r0) goto L28
            return r0
        L28:
            androidx.compose.runtime.MutableIntState r6 = r5.$count$delegate
            int r6 = com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.access$lambda_1127364115$lambda$26$lambda$23(r6)
            androidx.compose.runtime.MutableIntState r1 = r5.$count$delegate
            int r6 = r6 + (-1)
            com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.access$lambda_1127364115$lambda$26$lambda$24(r1, r6)
            androidx.compose.runtime.MutableIntState r6 = r5.$count$delegate
            int r6 = com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.access$lambda_1127364115$lambda$26$lambda$23(r6)
            if (r6 >= 0) goto L1a
            androidx.compose.runtime.MutableIntState r6 = r5.$count$delegate
            r1 = 59
            com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt.access$lambda_1127364115$lambda$26$lambda$24(r6, r1)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.ds.composables.ComposableSingletons$CountdownKt$lambda$1127364115$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
