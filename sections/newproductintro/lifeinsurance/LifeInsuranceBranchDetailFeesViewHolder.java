package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.widget.TextView;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import arrow.core.Either;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailFeesBinding;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.fees.CommonPricing2025StaticFees;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.Table;
import com.moneyfarm.ui.compose.CustodyFeeContentKt;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailFeesViewHolder.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailFeesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailFeesBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailFeesBinding;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailFeesBinding;", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Fees;", "formatPercentage", "", "percentage", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailFeesViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceBranchDetailFeesBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceBranchDetailFeesViewHolder(EntryLifeInsuranceBranchDetailFeesBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final EntryLifeInsuranceBranchDetailFeesBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bind(LifeInsuranceBranchDetail.Section.Fees data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof LifeInsuranceBranchDetail.Section.Fees.FirstBranch) {
            TextView footer = this.binding.footer;
            Intrinsics.checkNotNullExpressionValue(footer, "footer");
            footer.setVisibility(8);
        } else {
            if (!(data instanceof LifeInsuranceBranchDetail.Section.Fees.MultiBranch)) {
                throw new NoWhenBranchMatchedException();
            }
            TextView footer2 = this.binding.footer;
            Intrinsics.checkNotNullExpressionValue(footer2, "footer");
            footer2.setVisibility(0);
            this.binding.footer.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16211getProductDetailLifeInsuranceBranchesFeesFooterJxLJQgU(), new MfSParam[0]));
        }
        boolean z = true;
        final FeesTableBottomSheet.CustomContent.CustodyFeeData custodyFeeData = null;
        this.binding.headingTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16215getProductDetailLifeInsuranceBranchesFeesTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(data.getGuaranteedMoney()), false, 2, null))));
        this.binding.title.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16213getProductDetailLifeInsuranceBranchesFeesManagementTitleJxLJQgU(), new MfSParam[0]));
        Table table = this.binding.feesTable;
        Table.SectionModel[] sectionModelArr = new Table.SectionModel[2];
        Table.SectionModel.LabelValue[] labelValueArr = new Table.SectionModel.LabelValue[2];
        labelValueArr[0] = new Table.SectionModel.LabelValue(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16212getProductDetailLifeInsuranceBranchesFeesManagementJxLJQgU(), new MfSParam[0]), formatPercentage(data.getSeparateManagement()), null, null, 12, null);
        Float unitLinked = data.getUnitLinked();
        labelValueArr[1] = unitLinked != null ? new Table.SectionModel.LabelValue(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16217getProductDetailLifeInsuranceBranchesFeesUnitLinkedJxLJQgU(), new MfSParam[0]), formatPercentage(unitLinked.floatValue()), null, null, 12, null) : null;
        sectionModelArr[0] = new Table.SectionModel(null, 4, CollectionsKt.listOfNotNull((Object[]) labelValueArr));
        Float unitLinked2 = data.getUnitLinked();
        sectionModelArr[1] = unitLinked2 != null ? new Table.SectionModel(null, 0, CollectionsKt.listOf(new Table.SectionModel.LabelValueHighlight(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16216getProductDetailLifeInsuranceBranchesFeesTotalJxLJQgU(), new MfSParam[0]), formatPercentage(data.getSeparateManagement() + unitLinked2.floatValue()), null, 4, null)), 2, null) : null;
        table.setup(CollectionsKt.listOfNotNull((Object[]) sectionModelArr));
        ComposeView composeView = this.binding.customContent;
        Intrinsics.checkNotNull(composeView);
        ComposeView composeView2 = composeView;
        Either<MfErrorEntity, StaticFeesEntity> staticFees = data.getStaticFees();
        if (staticFees != null) {
            if (staticFees instanceof Either.Right) {
                StaticFeesEntity staticFeesEntity = (StaticFeesEntity) ((Either.Right) staticFees).getValue();
                if (staticFeesEntity != null) {
                    custodyFeeData = CommonPricing2025StaticFees.INSTANCE.custodyFeeData(staticFeesEntity);
                }
            } else if (staticFees instanceof Either.Left) {
                MfAlertUtils.INSTANCE.showError(this.binding.getRoot().getContext(), (MfErrorEntity) ((Either.Left) staticFees).getValue());
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (custodyFeeData != null) {
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1991740721, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFeesViewHolder$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit bind$lambda$9$lambda$8$lambda$7;
                        bind$lambda$9$lambda$8$lambda$7 = LifeInsuranceBranchDetailFeesViewHolder.bind$lambda$9$lambda$8$lambda$7(FeesTableBottomSheet.CustomContent.CustodyFeeData.this, (Composer) obj, ((Integer) obj2).intValue());
                        return bind$lambda$9$lambda$8$lambda$7;
                    }
                }));
                composeView2.setVisibility(z ? 0 : 8);
            }
        }
        z = false;
        composeView2.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$9$lambda$8$lambda$7(final FeesTableBottomSheet.CustomContent.CustodyFeeData custodyFeeData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@3825L196,87@3810L211:LifeInsuranceBranchDetailFeesViewHolder.kt#r8k8mq");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1991740721, i, -1, "com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFeesViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceBranchDetailFeesViewHolder.kt:87)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1685444013, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFeesViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit bind$lambda$9$lambda$8$lambda$7$lambda$6;
                    bind$lambda$9$lambda$8$lambda$7$lambda$6 = LifeInsuranceBranchDetailFeesViewHolder.bind$lambda$9$lambda$8$lambda$7$lambda$6(FeesTableBottomSheet.CustomContent.CustodyFeeData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return bind$lambda$9$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$9$lambda$8$lambda$7$lambda$6(FeesTableBottomSheet.CustomContent.CustodyFeeData custodyFeeData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@3851L148:LifeInsuranceBranchDetailFeesViewHolder.kt#r8k8mq");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1685444013, i, -1, "com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailFeesViewHolder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceBranchDetailFeesViewHolder.kt:88)");
            }
            CustodyFeeContentKt.CustodyFeeContent(custodyFeeData, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final String formatPercentage(float percentage) {
        return MfStringUtils.INSTANCE.formatPercentage(Double.valueOf(new BigDecimal(String.valueOf(percentage)).setScale(4, RoundingMode.HALF_UP).doubleValue()), percentage > 0.0f);
    }
}
