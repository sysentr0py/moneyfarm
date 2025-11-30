package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.domain.entities.LiveDataResult;
import kotlin.Metadata;

/* compiled from: XODiscoveryChildViewModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryChildViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "updateParentUiModel", "", "parentUIModel", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class XODiscoveryChildViewModel extends ViewModel {
    public static final int $stable = 8;

    public abstract void updateParentUiModel(LiveDataResult<XODiscoveryParentModel> parentUIModel);
}
