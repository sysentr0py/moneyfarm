package com.moneyfarm;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: MviViewModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004:\u0001\u0016B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\u0015R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR!\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/MviViewModel;", ExifInterface.LATITUDE_SOUTH, "N", "U", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "state$delegate", "Lkotlin/Lazy;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "navigationEvent$delegate", "onIntent", "", "intent", "(Ljava/lang/Object;)V", "NoState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public abstract class MviViewModel<S, N, U> extends ViewModel {
    public static final int $stable = 8;

    /* renamed from: state$delegate, reason: from kotlin metadata */
    private final Lazy state = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.MviViewModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MutableStateFlow state_delegate$lambda$0;
            state_delegate$lambda$0 = MviViewModel.state_delegate$lambda$0();
            return state_delegate$lambda$0;
        }
    });

    /* renamed from: navigationEvent$delegate, reason: from kotlin metadata */
    private final Lazy navigationEvent = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.MviViewModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Flow navigationEvent_delegate$lambda$1;
            navigationEvent_delegate$lambda$1 = MviViewModel.navigationEvent_delegate$lambda$1();
            return navigationEvent_delegate$lambda$1;
        }
    });

    public void onIntent(U intent) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableStateFlow state_delegate$lambda$0() {
        return StateFlowKt.MutableStateFlow(NoState.INSTANCE);
    }

    public StateFlow<S> getState() {
        return (StateFlow) this.state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Flow navigationEvent_delegate$lambda$1() {
        return FlowKt.flowOf(new Object[0]);
    }

    public Flow<N> getNavigationEvent() {
        return (Flow) this.navigationEvent.getValue();
    }

    /* compiled from: MviViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/MviViewModel$NoState;", "", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes7.dex */
    public static final class NoState {
        public static final int $stable = 0;
        public static final NoState INSTANCE = new NoState();

        private NoState() {
        }
    }
}
