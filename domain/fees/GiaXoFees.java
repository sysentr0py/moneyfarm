package com.moneyfarm.domain.fees;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.TagView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: GiaXoFees.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/fees/GiaXoFees;", "", "<init>", "()V", "getBottomSheetDataSync", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "getBottomSheetData", "Landroidx/lifecycle/LiveData;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GiaXoFees {
    public static final int $stable = 0;
    public static final GiaXoFees INSTANCE = new GiaXoFees();

    private GiaXoFees() {
    }

    public final FeesTableBottomSheet.BottomSheetData getBottomSheetDataSync(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        List listOf = CollectionsKt.listOf(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16010getPortfolioTagShareInvestingJxLJQgU(), new MfSParam[0]), TagView.Style.Tip.INSTANCE, null, null, 12, null));
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16592getProductIntroGiaExecutionOnlyFeesTableSubtitleJxLJQgU(), new MfSParam[0]);
        FeesTableBottomSheet.TableData.SectionData[] sectionDataArr = new FeesTableBottomSheet.TableData.SectionData[3];
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16582getProductIntroGiaExecutionOnlyFeesTableSection1TitleJxLJQgU(), new MfSParam[0]);
        List createListBuilder = CollectionsKt.createListBuilder(3);
        createListBuilder.add(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16579getProductIntroGiaExecutionOnlyFeesTableSection1Entry1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16583getProductIntroGiaExecutionOnlyFeesTableSection1Value1JxLJQgU(), new MfSParam[0]), null, 4, null));
        if (platform == PlatformEntity.IT) {
            createListBuilder.add(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16580getProductIntroGiaExecutionOnlyFeesTableSection1Entry2JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16584getProductIntroGiaExecutionOnlyFeesTableSection1Value2JxLJQgU(), new MfSParam[0]), null, 4, null));
        }
        createListBuilder.add(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16581getProductIntroGiaExecutionOnlyFeesTableSection1Entry3JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16585getProductIntroGiaExecutionOnlyFeesTableSection1Value3JxLJQgU(), new MfSParam[0]), null, 4, null));
        Unit unit = Unit.INSTANCE;
        sectionDataArr[0] = new FeesTableBottomSheet.TableData.SectionData(m12700smithersCeaDx_A2, CollectionsKt.build(createListBuilder));
        sectionDataArr[1] = new FeesTableBottomSheet.TableData.SectionData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16587getProductIntroGiaExecutionOnlyFeesTableSection2TitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16586getProductIntroGiaExecutionOnlyFeesTableSection2Entry1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16588getProductIntroGiaExecutionOnlyFeesTableSection2Value1JxLJQgU(), new MfSParam[0]), null, 4, null)));
        sectionDataArr[2] = new FeesTableBottomSheet.TableData.SectionData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16590getProductIntroGiaExecutionOnlyFeesTableSection3TitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData.EntryData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16589getProductIntroGiaExecutionOnlyFeesTableSection3Entry1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16591getProductIntroGiaExecutionOnlyFeesTableSection3Value1JxLJQgU(), new MfSParam[0]), null, 4, null)));
        return new FeesTableBottomSheet.BottomSheetData(null, null, m12700smithersCeaDx_A, null, CollectionsKt.listOf(new FeesTableBottomSheet.TableData("", CollectionsKt.listOf((Object[]) sectionDataArr), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16578getProductIntroGiaExecutionOnlyFeesTableFooterJxLJQgU(), new MfSParam[0]), null, null, null, null, MenuKt.InTransitionDuration, null)), listOf, null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16577getProductIntroGiaExecutionOnlyFeesTableCtaJxLJQgU(), new MfSParam[0]), 75, null);
    }

    public final LiveData<FeesUtils.FeesUI.Success> getBottomSheetData(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        return FlowLiveDataConversions.asLiveData$default(FlowKt.flow(new GiaXoFees$getBottomSheetData$1(platform, null)), (CoroutineContext) null, 0L, 3, (Object) null);
    }
}
