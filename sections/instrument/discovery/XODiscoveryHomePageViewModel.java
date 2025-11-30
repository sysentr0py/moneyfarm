package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import java.util.UUID;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: XODiscoveryHomePageViewModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomePageViewModel;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryChildViewModel;", "<init>", "()V", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "selectAssetType", "", "typeEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "reloadSection", "sectionId", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "reloadSection-nrCZvp4", "(Ljava/util/UUID;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class XODiscoveryHomePageViewModel extends XODiscoveryChildViewModel {
    public static final int $stable = 8;

    public abstract Flow<XODiscoveryHomeSideEffect> getSideEffectFlow();

    public abstract StateFlow<LiveDataResult<XODiscoveryHomeUIModel>> getUiStateFlow();

    /* renamed from: reloadSection-nrCZvp4, reason: not valid java name */
    public abstract void mo19235reloadSectionnrCZvp4(UUID sectionId);

    public abstract void selectAssetType(AssetTypeEntity typeEntity);
}
