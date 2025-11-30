package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.Payment;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.domain.DoubleExtensions;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.TimelineContent;
import com.moneyfarm.ui.common.ContentCard;
import defpackage.getReadableAddress;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DirectDebitTransferConfirmComponent.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/DirectDebitTransferConfirmComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/core/Datamanager;)V", "mCell", "Lcom/moneyfarm/ui/common/ContentCard;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class DirectDebitTransferConfirmComponent extends AbsComponent {
    public static final int $stable = 8;
    private final Datamanager datamanager;
    private final ContentCard mCell;

    /* compiled from: DirectDebitTransferConfirmComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Payment.Frequency.values().length];
            try {
                iArr[Payment.Frequency.OneTime.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Payment.Frequency.Monthly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DirectDebitTransferConfirmComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, Datamanager datamanager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate, datamanager);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DirectDebitTransferConfirmComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, Datamanager datamanager) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.datamanager = datamanager;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContentCard contentCard = new ContentCard(context);
        this.mCell = contentCard;
        this.itemView.setId(R.id.wizard_direct_debit_transfer_component);
        binding.contentWrapper.addView(contentCard);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Payment.Frequency frequency;
        String m12700smithersCeaDx_A;
        String m12700smithersCeaDx_A2;
        int i;
        int i2;
        List listOf;
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        Object param = component.getParam("frequency");
        String str = param instanceof String ? (String) param : null;
        Payment.Frequency[] values = Payment.Frequency.values();
        int length = values.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                frequency = null;
                break;
            }
            frequency = values[i3];
            Payment.Frequency frequency2 = frequency;
            if (str != null && StringsKt.equals(str, frequency2.getKey(), true)) {
                break;
            } else {
                i3++;
            }
        }
        Payment.Frequency frequency3 = frequency;
        if (frequency3 == null) {
            return;
        }
        Object param2 = component.getParam("paymentDay");
        Long l = param2 instanceof Long ? (Long) param2 : null;
        long longValue = l != null ? l.longValue() : 0L;
        Object param3 = component.getParam("customerName");
        String str2 = param3 instanceof String ? (String) param3 : null;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        Object param4 = component.getParam(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
        Double d = param4 instanceof Double ? (Double) param4 : null;
        String formatAmount$default = MfStringUtils.formatAmount$default(mfStringUtils, d != null ? DoubleExtensions.INSTANCE.floor(d.doubleValue(), 0) : 0.0d, false, false, (String) null, false, 28, (Object) null);
        Object param5 = component.getParam("customerIban");
        String str3 = param5 instanceof String ? (String) param5 : null;
        Context context = this.mCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        headerSimple.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0));
        int i4 = WhenMappings.$EnumSwitchMapping$0[frequency3.ordinal()];
        if (i4 == 1) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12977getAddFundsConfirmDirectDebitSingleSummarySectionTitleJxLJQgU(), new MfSParam[0]);
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12967getAddFundsConfirmDirectDebitMonthlySummarySectionTitleJxLJQgU(), new MfSParam[0]);
        }
        HeaderSimple.setSubtitle$default(headerSimple, m12700smithersCeaDx_A, 0, 2, null);
        this.mCell.addContent(headerSimple);
        ContentCard contentCard = this.mCell;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17668getWizardComponentDirectDebitFrequencyJxLJQgU(), new MfSParam[0]);
        int i5 = WhenMappings.$EnumSwitchMapping$0[frequency3.ordinal()];
        if (i5 == 1) {
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17670getWizardComponentDirectDebitFrequencyOneTimeJxLJQgU(), new MfSParam[0]);
        } else {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17669getWizardComponentDirectDebitFrequencyMonthlyJxLJQgU(), new MfSParam(MfSParam.Key.PaymentDay.INSTANCE, longValue));
        }
        contentCard.addContent(createDetailContentRow(context2, m12700smithersCeaDx_A3, m12700smithersCeaDx_A2));
        ContentCard contentCard2 = this.mCell;
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        contentCard2.addContent(createDetailContentRow(context3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17667getWizardComponentDirectDebitDebtorJxLJQgU(), new MfSParam[0]), str2));
        ContentCard contentCard3 = this.mCell;
        Context context4 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        contentCard3.addContent(createDetailContentRow(context4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17671getWizardComponentDirectDebitIbanJxLJQgU(), new MfSParam[0]), str3));
        ContentCard contentCard4 = this.mCell;
        Context context5 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        contentCard4.addContent(createDetailContentRow(context5, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17664getWizardComponentDirectDebitAmountJxLJQgU(), new MfSParam[0]), formatAmount$default));
        ContentCard contentCard5 = this.mCell;
        Context context6 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        contentCard5.addContent(createDetailContentRow(context6, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17665getWizardComponentDirectDebitBeneficiaryJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17666getWizardComponentDirectDebitBeneficiaryNameJxLJQgU(), new MfSParam[0])));
        Context context7 = this.mCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        HeaderSimple headerSimple2 = new HeaderSimple(context7, null, 0, 6, null);
        HeaderSimple.setPaddingRes$default(headerSimple2, Integer.valueOf(R.dimen.CommonMargin0), null, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), 2, null);
        HeaderSimple.setSubtitle$default(headerSimple2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12978getAddFundsConfirmDirectDebitTimelineSectionTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
        this.mCell.addContent(headerSimple2);
        Context context8 = this.mCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        TimelineContent timelineContent = new TimelineContent(context8);
        int i6 = WhenMappings.$EnumSwitchMapping$0[frequency3.ordinal()];
        if (i6 == 1) {
            i = 0;
            i2 = 2;
            listOf = CollectionsKt.listOf((Object[]) new TimelineContent.ContentWrapper[]{new TimelineContent.ContentWrapper(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12969getAddFundsConfirmDirectDebitSingleStep1NameJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, MfStringUtils.INSTANCE.formatDateShort(Calendar.getInstance(getReadableAddress.getTimeZone(this.datamanager.getPlatform())).getTime()))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12970getAddFundsConfirmDirectDebitSingleStep1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12968getAddFundsConfirmDirectDebitSingleStep1DescriptionJxLJQgU(), new MfSParam[0]), null, null, 24, null), new TimelineContent.ContentWrapper(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12972getAddFundsConfirmDirectDebitSingleStep2NameJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12973getAddFundsConfirmDirectDebitSingleStep2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12971getAddFundsConfirmDirectDebitSingleStep2DescriptionJxLJQgU(), new MfSParam[0]), null, null, 24, null), new TimelineContent.ContentWrapper(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12975getAddFundsConfirmDirectDebitSingleStep3NameJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12976getAddFundsConfirmDirectDebitSingleStep3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12974getAddFundsConfirmDirectDebitSingleStep3DescriptionJxLJQgU(), new MfSParam[0]), null, null, 24, null)});
        } else {
            if (i6 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listOf = CollectionsKt.listOf((Object[]) new TimelineContent.ContentWrapper[]{new TimelineContent.ContentWrapper(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12962getAddFundsConfirmDirectDebitMonthlyStep1NameJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, longValue)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12963getAddFundsConfirmDirectDebitMonthlyStep1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12961getAddFundsConfirmDirectDebitMonthlyStep1DescriptionJxLJQgU(), new MfSParam[0]), null, null, 24, null), new TimelineContent.ContentWrapper(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12965getAddFundsConfirmDirectDebitMonthlyStep2NameJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12966getAddFundsConfirmDirectDebitMonthlyStep2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12964getAddFundsConfirmDirectDebitMonthlyStep2DescriptionJxLJQgU(), new MfSParam[0]), null, null, 24, null)});
            i2 = 2;
            i = 0;
        }
        TimelineContent.setContent$default(timelineContent, listOf, i, i2, null);
        this.mCell.addContent(timelineContent);
    }
}
