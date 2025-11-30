package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.domain.entities.LiveDataResult;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: XODiscoveryParentViewModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentUISideEffect;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "reloadPage", "", "updateArgs", "newArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class XODiscoveryParentViewModel extends ViewModel {
    public static final int $stable = 8;

    public abstract Flow<XODiscoveryParentUISideEffect> getSideEffectFlow();

    public abstract StateFlow<LiveDataResult<XODiscoveryParentModel>> getUiStateFlow();

    public abstract void reloadPage();

    public abstract void updateArgs(XODiscoveryRootArgs newArgs);
}
