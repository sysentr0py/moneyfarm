package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: XOCollectionGroupPageViewModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupPageViewModel;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryChildViewModel;", "<init>", "()V", "navArgs", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "getNavArgs", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRoute$CollectionGroup;", "uiModelFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;", "getUiModelFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "reloadPage", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class XOCollectionGroupPageViewModel extends XODiscoveryChildViewModel {
    public static final int $stable = 8;

    public abstract XODiscoveryRoute.CollectionGroup getNavArgs();

    public abstract StateFlow<XOCollectionGroupUIModel> getUiModelFlow();

    public abstract void reloadPage();
}
