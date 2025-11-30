package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: XOSearchPageViewModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\nH&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR&\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000e0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryChildViewModel;", "<init>", "()V", "navArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search;", "getNavArgs", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$Search;", "searchQueryFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getSearchQueryFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "uiStateFlow", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageCustomListItem;", "getUiStateFlow", "selectAssetType", "", "typeEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "setQuery", "query", "PagingError", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class XOSearchPageViewModel extends XODiscoveryChildViewModel {
    public static final int $stable = 8;

    public abstract XODiscoveryRoute.Search getNavArgs();

    public abstract StateFlow<String> getSearchQueryFlow();

    public abstract StateFlow<LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> getUiStateFlow();

    public abstract void selectAssetType(AssetTypeEntity typeEntity);

    public abstract void setQuery(String query);

    /* compiled from: XOSearchPageViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel$PagingError;", "", "<init>", "()V", "NoQuery", "NoResults", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel$PagingError$NoQuery;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel$PagingError$NoResults;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class PagingError extends Throwable {
        public static final int $stable = 8;

        public /* synthetic */ PagingError(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PagingError() {
        }

        /* compiled from: XOSearchPageViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel$PagingError$NoQuery;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel$PagingError;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class NoQuery extends PagingError {
            public static final int $stable = 8;

            public NoQuery() {
                super(null);
            }
        }

        /* compiled from: XOSearchPageViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel$PagingError$NoResults;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel$PagingError;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class NoResults extends PagingError {
            public static final int $stable = 8;

            public NoResults() {
                super(null);
            }
        }
    }
}
