package com.moneyfarm.domain.fees;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.TagView;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: GiaAdviceAndExecutionFees.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/fees/GiaAdviceAndExecutionFees;", "", "<init>", "()V", "getBottomSheetDataSync", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "table", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "getBottomSheetData", "Landroidx/lifecycle/LiveData;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GiaAdviceAndExecutionFees {
    public static final int $stable = 0;
    public static final GiaAdviceAndExecutionFees INSTANCE = new GiaAdviceAndExecutionFees();

    private GiaAdviceAndExecutionFees() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeesTableBottomSheet.BottomSheetData getBottomSheetDataSync(StaticFeesEntity table) {
        return new FeesTableBottomSheet.BottomSheetData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16570getProductIntroGiaAdviceAndExecutionFeesTableTitleJxLJQgU(), new MfSParam[0]), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16568x6ba3ed76(), new MfSParam[0]), null, CollectionsKt.listOf(new FeesTableBottomSheet.TableData("", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", CollectionsKt.listOfNotNull(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16567x5ee2052d(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16569xad592b0e(), new MfSParam[0]), null, 4, null)))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16566getProductIntroGiaAdviceAndExecutionFeesTableFooterJxLJQgU(), new MfSParam[0]), null, null, null, null, MenuKt.InTransitionDuration, null)), CollectionsKt.listOf(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16001getPortfolioTagAdviceExecutionJxLJQgU(), new MfSParam[0]), TagView.Style.Tip.INSTANCE, null, null, 12, null)), table != null ? CommonPricing2025StaticFees.INSTANCE.custodyFeeData(table) : null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16565getProductIntroGiaAdviceAndExecutionFeesTableCtaJxLJQgU(), new MfSParam[0]), 10, null);
    }

    public final LiveData<FeesUtils.FeesUI> getBottomSheetData(GetStaticFeesUseCase getStaticFeesUseCase) {
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        return FlowLiveDataConversions.asLiveData$default(FlowKt.flow(new GiaAdviceAndExecutionFees$getBottomSheetData$1(getStaticFeesUseCase, null)), (CoroutineContext) null, 0L, 3, (Object) null);
    }
}
