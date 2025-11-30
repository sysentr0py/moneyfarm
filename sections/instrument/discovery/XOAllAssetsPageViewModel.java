package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: XOAllAssetsPageViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u0016\u0010\u0017\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H&J\b\u0010\u001b\u001a\u00020\u0014H&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R&\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsPageViewModel;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryChildViewModel;", "<init>", "()V", "navArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "getNavArgs", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$AllAssets;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "searchSupported", "", "getSearchSupported", "()Z", "selectAssetType", "", "typeEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "selectSort", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "reloadPage", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class XOAllAssetsPageViewModel extends XODiscoveryChildViewModel {
    public static final int $stable = 8;

    public abstract XODiscoveryRoute.AllAssets getNavArgs();

    public abstract boolean getSearchSupported();

    public abstract StateFlow<LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> getUiStateFlow();

    public abstract void reloadPage();

    public abstract void selectAssetType(AssetTypeEntity typeEntity);

    public abstract void selectSort(SortTypeEntity<InstrumentsSortFieldEntity> sort);
}
