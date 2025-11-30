package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: XOAllAssetsFiltersSheetViewModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsFiltersSheetViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "_filtersUIStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getSelectedAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "filtersUIStateFlow", "getFiltersUIStateFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "selectSort", "", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOAllAssetsFiltersSheetViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<XOFiltersUIModel> _filtersUIStateFlow;
    private final MutableStateFlow<XOFiltersUIModel> filtersUIStateFlow;
    private final AssetTypeEntity selectedAssetType;

    public XOAllAssetsFiltersSheetViewModel(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        XODiscoveryRoute.AllAssetsFilters fromSavedStateHandle = XODiscoveryRoute.AllAssetsFilters.INSTANCE.fromSavedStateHandle(savedStateHandle);
        MutableStateFlow<XOFiltersUIModel> MutableStateFlow = StateFlowKt.MutableStateFlow(fromSavedStateHandle.getFilters());
        this._filtersUIStateFlow = MutableStateFlow;
        this.selectedAssetType = fromSavedStateHandle.getSelectedAssetType();
        this.filtersUIStateFlow = MutableStateFlow;
    }

    public final AssetTypeEntity getSelectedAssetType() {
        return this.selectedAssetType;
    }

    public final MutableStateFlow<XOFiltersUIModel> getFiltersUIStateFlow() {
        return this.filtersUIStateFlow;
    }

    public final void selectSort(SortTypeEntity<InstrumentsSortFieldEntity> sort) {
        XOFiltersUIModel value;
        Intrinsics.checkNotNullParameter(sort, "sort");
        MutableStateFlow<XOFiltersUIModel> mutableStateFlow = this._filtersUIStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, XOFiltersUIModel.copy$default(value, sort, null, 2, null)));
    }
}
