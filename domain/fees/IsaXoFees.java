package com.moneyfarm.domain.fees;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.TagView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: IsaXoFees.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/fees/IsaXoFees;", "", "<init>", "()V", "getBottomSheetDataSync", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "getBottomSheetData", "Landroidx/lifecycle/LiveData;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IsaXoFees {
    public static final int $stable = 0;
    public static final IsaXoFees INSTANCE = new IsaXoFees();

    private IsaXoFees() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FeesTableBottomSheet.BottomSheetData getBottomSheetDataSync() {
        List listOf = CollectionsKt.listOf(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16010getPortfolioTagShareInvestingJxLJQgU(), new MfSParam[0]), TagView.Style.Tip.INSTANCE, null, null, 12, null));
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16650getProductIntroIsaExecutionOnlyFeesTableSubtitleJxLJQgU(), new MfSParam[0]);
        int i = 4;
        FeesTableBottomSheet.TableData.SectionData[] sectionDataArr = {new FeesTableBottomSheet.TableData.SectionData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16641getProductIntroIsaExecutionOnlyFeesTableSection1TitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOfNotNull((Object[]) new FeesTableBottomSheet.TableData.SectionData.EntryData[]{new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16639getProductIntroIsaExecutionOnlyFeesTableSection1Entry1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16642getProductIntroIsaExecutionOnlyFeesTableSection1Value1JxLJQgU(), new MfSParam[0]), null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16640getProductIntroIsaExecutionOnlyFeesTableSection1Entry3JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16643getProductIntroIsaExecutionOnlyFeesTableSection1Value3JxLJQgU(), new MfSParam[0]), null, 4, null)})), new FeesTableBottomSheet.TableData.SectionData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16645getProductIntroIsaExecutionOnlyFeesTableSection2TitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16644getProductIntroIsaExecutionOnlyFeesTableSection2Entry1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16646getProductIntroIsaExecutionOnlyFeesTableSection2Value1JxLJQgU(), new MfSParam[0]), null, i, null))), new FeesTableBottomSheet.TableData.SectionData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16648getProductIntroIsaExecutionOnlyFeesTableSection3TitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16647getProductIntroIsaExecutionOnlyFeesTableSection3Entry1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16649getProductIntroIsaExecutionOnlyFeesTableSection3Value1JxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)))};
        String str = "";
        FeesTableBottomSheet.FeaturesData featuresData = null;
        Object[] objArr = 0 == true ? 1 : 0;
        return new FeesTableBottomSheet.BottomSheetData(null, null, m12700smithersCeaDx_A, null, CollectionsKt.listOf(new FeesTableBottomSheet.TableData(str, CollectionsKt.listOf((Object[]) sectionDataArr), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16638getProductIntroIsaExecutionOnlyFeesTableFooterJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, featuresData, 0 == true ? 1 : 0, objArr, MenuKt.InTransitionDuration, null)), listOf, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16637getProductIntroIsaExecutionOnlyFeesTableCtaJxLJQgU(), new MfSParam[0]), 75, null);
    }

    public final LiveData<FeesUtils.FeesUI.Success> getBottomSheetData() {
        return FlowLiveDataConversions.asLiveData$default(FlowKt.flow(new IsaXoFees$getBottomSheetData$1(null)), (CoroutineContext) null, 0L, 3, (Object) null);
    }
}
