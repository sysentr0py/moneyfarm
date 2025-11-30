package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.Context;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.data.legacy.Beneficiary;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsBlockBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsCustomisationThematicBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsEntryBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsInvestmentFocusBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsSelectableEntryBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import com.moneyfarm.ui.TagView;
import defpackage.SpanEntry;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: PortfolioPreviewDetails.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00170\u001dJ$\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#J\u0018\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J1\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewDetails;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/AbsPortfolioPreviewCollapsableSection;", "<init>", "()V", "detailsCardCollapsedDescription", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewDetailsEntryBinding;", "detailsCardCollapsedBeneficiary", "detailsCardCollapsedInvestmentAllocation", "detailsCardCollapsedInvestmentFocus", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewDetailsInvestmentFocusBinding;", "detailsCardCollapsedCustomisationThematic", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewDetailsCustomisationThematicBinding;", "detailsCardExpandedDescription", "detailsCardExpandedBeneficiary", "detailsCardExpandedTimeHorizon", "detailsCardExpandedInitialContribution", "detailsCardExpandedMonthlyContribution", "detailsCardExpandedInvestmentAllocation", "detailsCardExpandedInvestmentFocus", "detailsCardExpandedCustomisationThematic", "detailsCardExpandedManagementType", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewDetailsSelectableEntryBinding;", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewDetailsBinding;", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "onAlternativeProductClick", "Lkotlin/Function1;", "Lcom/moneyfarm/data/publicApi/Product;", "select", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "pageFragment", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "setupSustainabilityAlert", "state", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$SustainabilityUiState;", "alert", "Lcom/moneyfarm/ds/components/NotificationView;", "getPortfolioDescriptionKey", "", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "riskLevel", "", "complexity", "(Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Lcom/moneyfarm/data/enum/InvestmentStyle;Ljava/lang/Long;Ljava/lang/Long;)Ljava/lang/String;", "setupInvestmentInfo", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewDetails extends AbsPortfolioPreviewCollapsableSection {
    public static final int $stable = 8;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardCollapsedBeneficiary;
    private ScreenPortfolioPreviewDetailsCustomisationThematicBinding detailsCardCollapsedCustomisationThematic;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardCollapsedDescription;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardCollapsedInvestmentAllocation;
    private ScreenPortfolioPreviewDetailsInvestmentFocusBinding detailsCardCollapsedInvestmentFocus;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardExpandedBeneficiary;
    private ScreenPortfolioPreviewDetailsCustomisationThematicBinding detailsCardExpandedCustomisationThematic;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardExpandedDescription;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardExpandedInitialContribution;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardExpandedInvestmentAllocation;
    private ScreenPortfolioPreviewDetailsInvestmentFocusBinding detailsCardExpandedInvestmentFocus;
    private ScreenPortfolioPreviewDetailsSelectableEntryBinding detailsCardExpandedManagementType;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardExpandedMonthlyContribution;
    private ScreenPortfolioPreviewDetailsEntryBinding detailsCardExpandedTimeHorizon;

    /* compiled from: PortfolioPreviewDetails.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[InvestmentAllocationEntity.values().length];
            try {
                iArr[InvestmentAllocationEntity.Fixed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvestmentAllocationEntity.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvestmentAllocationEntity.ManagedComponents.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvestmentAllocationEntity.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentStyle.values().length];
            try {
                iArr2[InvestmentStyle.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InvestmentStyle.Classic.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InvestmentStyle.ESG.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InvestmentStyle.CustomBlend.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[InvestmentStyle.Thematic.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PortfolioType.values().length];
            try {
                iArr3[PortfolioType.PIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[PortfolioType.SIPP.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x016a, code lost:
    
        if (r6 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x02f6, code lost:
    
        if (r8 == null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void init(ScreenPortfolioPreviewDetailsBinding binding, VMPortfolioPreview component, final Function1<? super Product, Unit> onAlternativeProductClick) {
        String str;
        String str2;
        String str3;
        int i;
        int i2;
        Pair pair;
        String str4;
        ViewBinding viewBinding;
        ViewBinding viewBinding2;
        String m17900x5ac7bf1b;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAlternativeProductClick, "onAlternativeProductClick");
        binding.detailsHeader.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17889getWizardComponentPortfolioPreviewOverviewTitleJxLJQgU(), new MfSParam[0]));
        ScreenPortfolioPreviewDetailsEntryBinding inflate = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.detailsCardCollapsedDescription = inflate;
        ScreenPortfolioPreviewDetailsEntryBinding inflate2 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        this.detailsCardExpandedDescription = inflate2;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17895x4b202a8e(), new MfSParam[0]);
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding = this.detailsCardCollapsedDescription;
        if (screenPortfolioPreviewDetailsEntryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedDescription");
            screenPortfolioPreviewDetailsEntryBinding = null;
        }
        String str5 = m12700smithersCeaDx_A;
        screenPortfolioPreviewDetailsEntryBinding.detailsEntryTitle.setText(str5);
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding2 = this.detailsCardExpandedDescription;
        if (screenPortfolioPreviewDetailsEntryBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedDescription");
            screenPortfolioPreviewDetailsEntryBinding2 = null;
        }
        screenPortfolioPreviewDetailsEntryBinding2.detailsEntryTitle.setText(str5);
        Unit unit = Unit.INSTANCE;
        ScreenPortfolioPreviewDetailsEntryBinding inflate3 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
        this.detailsCardCollapsedBeneficiary = inflate3;
        ScreenPortfolioPreviewDetailsEntryBinding inflate4 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
        this.detailsCardExpandedBeneficiary = inflate4;
        Beneficiary portfolioBeneficiary = component.getPortfolioBeneficiary();
        if (portfolioBeneficiary != null) {
            i = 2;
            i2 = 1;
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17784getWizardComponentPortfolioPreviewBeneficiaryLabelJxLJQgU(), new MfSParam[0]);
            str = "detailsCardExpandedBeneficiary";
            str2 = "detailsCardCollapsedDescription";
            str3 = "detailsCardExpandedDescription";
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17785getWizardComponentPortfolioPreviewBeneficiaryValueJxLJQgU(), new MfSParam(MfSParam.Key.FirstName.INSTANCE, portfolioBeneficiary.getFirstName()), new MfSParam(MfSParam.Key.LastName.INSTANCE, portfolioBeneficiary.getLastName()), new MfSParam(MfSParam.Key.DateOfBirth.INSTANCE, MfStringUtils.INSTANCE.formatDateShort(MfStringUtils.INSTANCE.parseServerDate(portfolioBeneficiary.getDateOfBirth()))));
            ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding3 = this.detailsCardCollapsedBeneficiary;
            if (screenPortfolioPreviewDetailsEntryBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedBeneficiary");
                screenPortfolioPreviewDetailsEntryBinding3 = null;
            }
            LinearLayout root = screenPortfolioPreviewDetailsEntryBinding3.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(0);
            String str6 = m12700smithersCeaDx_A2;
            screenPortfolioPreviewDetailsEntryBinding3.detailsEntryTitle.setText(str6);
            String str7 = m12700smithersCeaDx_A3;
            screenPortfolioPreviewDetailsEntryBinding3.detailsEntryText.setText(str7);
            ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding4 = this.detailsCardExpandedBeneficiary;
            if (screenPortfolioPreviewDetailsEntryBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                screenPortfolioPreviewDetailsEntryBinding4 = null;
            }
            LinearLayout root2 = screenPortfolioPreviewDetailsEntryBinding4.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(0);
            screenPortfolioPreviewDetailsEntryBinding4.detailsEntryTitle.setText(str6);
            screenPortfolioPreviewDetailsEntryBinding4.detailsEntryText.setText(str7);
        } else {
            str = "detailsCardExpandedBeneficiary";
            str2 = "detailsCardCollapsedDescription";
            str3 = "detailsCardExpandedDescription";
            i = 2;
            i2 = 1;
        }
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding5 = this.detailsCardCollapsedBeneficiary;
        if (screenPortfolioPreviewDetailsEntryBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedBeneficiary");
            screenPortfolioPreviewDetailsEntryBinding5 = null;
        }
        LinearLayout root3 = screenPortfolioPreviewDetailsEntryBinding5.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(8);
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding6 = this.detailsCardExpandedBeneficiary;
        if (screenPortfolioPreviewDetailsEntryBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            screenPortfolioPreviewDetailsEntryBinding6 = null;
        }
        LinearLayout root4 = screenPortfolioPreviewDetailsEntryBinding6.getRoot();
        Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
        root4.setVisibility(8);
        Unit unit2 = Unit.INSTANCE;
        Unit unit3 = Unit.INSTANCE;
        ScreenPortfolioPreviewDetailsEntryBinding inflate5 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
        this.detailsCardExpandedTimeHorizon = inflate5;
        ScreenPortfolioPreviewDetailsEntryBinding inflate6 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)");
        this.detailsCardExpandedInitialContribution = inflate6;
        ScreenPortfolioPreviewDetailsEntryBinding inflate7 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)");
        this.detailsCardExpandedMonthlyContribution = inflate7;
        ScreenPortfolioPreviewDetailsEntryBinding inflate8 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)");
        this.detailsCardCollapsedInvestmentAllocation = inflate8;
        ScreenPortfolioPreviewDetailsEntryBinding inflate9 = ScreenPortfolioPreviewDetailsEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate9, "inflate(...)");
        this.detailsCardExpandedInvestmentAllocation = inflate9;
        String m21204getInvestmentAllocationDescriptionKey2ABpdfo = component.m21204getInvestmentAllocationDescriptionKey2ABpdfo();
        if (m21204getInvestmentAllocationDescriptionKey2ABpdfo != null) {
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17899xa3ed95e5(), new MfSParam[0]);
            String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(m21204getInvestmentAllocationDescriptionKey2ABpdfo, new MfSParam[0]);
            MfS.Companion companion = MfS.INSTANCE;
            int i3 = WhenMappings.$EnumSwitchMapping$0[component.getInvestmentAllocation().ordinal()];
            if (i3 == i2) {
                m17900x5ac7bf1b = MfSSmithersKey.INSTANCE.m17900x5ac7bf1b();
            } else if (i3 == i) {
                m17900x5ac7bf1b = MfSSmithersKey.INSTANCE.m17903x7119f006();
            } else if (i3 == 3) {
                m17900x5ac7bf1b = MfSSmithersKey.INSTANCE.m17903x7119f006();
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                m17900x5ac7bf1b = MfSSmithersKey.INSTANCE.m17903x7119f006();
            }
            String m12700smithersCeaDx_A6 = companion.m12700smithersCeaDx_A(m17900x5ac7bf1b, new MfSParam[0]);
            ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding7 = this.detailsCardCollapsedInvestmentAllocation;
            if (screenPortfolioPreviewDetailsEntryBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentAllocation");
                screenPortfolioPreviewDetailsEntryBinding7 = null;
            }
            LinearLayout root5 = screenPortfolioPreviewDetailsEntryBinding7.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            root5.setVisibility(0);
            TextView detailsEntryTitle = screenPortfolioPreviewDetailsEntryBinding7.detailsEntryTitle;
            Intrinsics.checkNotNullExpressionValue(detailsEntryTitle, "detailsEntryTitle");
            String str8 = m12700smithersCeaDx_A4;
            DSExtensionsKt.setTextAndHideIfEmpty(detailsEntryTitle, str8);
            TextView detailsEntryText = screenPortfolioPreviewDetailsEntryBinding7.detailsEntryText;
            Intrinsics.checkNotNullExpressionValue(detailsEntryText, "detailsEntryText");
            String str9 = m12700smithersCeaDx_A5;
            DSExtensionsKt.setTextAndHideIfEmpty(detailsEntryText, str9);
            TagView tagView = screenPortfolioPreviewDetailsEntryBinding7.detailsEntryTag;
            Intrinsics.checkNotNull(tagView);
            tagView.setVisibility(0);
            tagView.setStyle(TagView.Style.Neutral.INSTANCE);
            String str10 = m12700smithersCeaDx_A6;
            tagView.setText(str10);
            ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding8 = this.detailsCardExpandedInvestmentAllocation;
            if (screenPortfolioPreviewDetailsEntryBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentAllocation");
                screenPortfolioPreviewDetailsEntryBinding8 = null;
            }
            LinearLayout root6 = screenPortfolioPreviewDetailsEntryBinding8.getRoot();
            Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
            root6.setVisibility(0);
            TextView detailsEntryTitle2 = screenPortfolioPreviewDetailsEntryBinding8.detailsEntryTitle;
            Intrinsics.checkNotNullExpressionValue(detailsEntryTitle2, "detailsEntryTitle");
            DSExtensionsKt.setTextAndHideIfEmpty(detailsEntryTitle2, str8);
            TextView detailsEntryText2 = screenPortfolioPreviewDetailsEntryBinding8.detailsEntryText;
            Intrinsics.checkNotNullExpressionValue(detailsEntryText2, "detailsEntryText");
            DSExtensionsKt.setTextAndHideIfEmpty(detailsEntryText2, str9);
            TagView tagView2 = screenPortfolioPreviewDetailsEntryBinding8.detailsEntryTag;
            Intrinsics.checkNotNull(tagView2);
            tagView2.setVisibility(0);
            tagView2.setStyle(TagView.Style.Neutral.INSTANCE);
            tagView2.setText(str10);
        }
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding9 = this.detailsCardCollapsedInvestmentAllocation;
        if (screenPortfolioPreviewDetailsEntryBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentAllocation");
            screenPortfolioPreviewDetailsEntryBinding9 = null;
        }
        LinearLayout root7 = screenPortfolioPreviewDetailsEntryBinding9.getRoot();
        Intrinsics.checkNotNullExpressionValue(root7, "getRoot(...)");
        root7.setVisibility(8);
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding10 = this.detailsCardExpandedInvestmentAllocation;
        if (screenPortfolioPreviewDetailsEntryBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentAllocation");
            screenPortfolioPreviewDetailsEntryBinding10 = null;
        }
        LinearLayout root8 = screenPortfolioPreviewDetailsEntryBinding10.getRoot();
        Intrinsics.checkNotNullExpressionValue(root8, "getRoot(...)");
        root8.setVisibility(8);
        Unit unit4 = Unit.INSTANCE;
        Unit unit5 = Unit.INSTANCE;
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding inflate10 = ScreenPortfolioPreviewDetailsInvestmentFocusBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate10, "inflate(...)");
        CustomizationUtils.INSTANCE.setAlphaSelector(inflate10.detailsEntryEsgImpactFooter.esgRatingFooter);
        ImageView imageView = inflate10.detailsEntryEsgImpactFooter.infoIcon;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
        Context context = inflate10.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(icon.drawable(context, Unicons.Common.InfoCircleSmall.getSize(), 0, R.color.TextLabelLight));
        this.detailsCardCollapsedInvestmentFocus = inflate10;
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding inflate11 = ScreenPortfolioPreviewDetailsInvestmentFocusBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate11, "inflate(...)");
        CustomizationUtils.INSTANCE.setAlphaSelector(inflate11.detailsEntryEsgImpactFooter.esgRatingFooter);
        ImageView imageView2 = inflate11.detailsEntryEsgImpactFooter.infoIcon;
        HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("information-circle");
        Context context2 = inflate11.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView2.setImageDrawable(icon2.drawable(context2, Unicons.Common.InfoCircleSmall.getSize(), 0, R.color.TextLabelLight));
        this.detailsCardExpandedInvestmentFocus = inflate11;
        String m12700smithersCeaDx_A7 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17906x6a377abf(), new MfSParam[0]);
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding = this.detailsCardCollapsedInvestmentFocus;
        if (screenPortfolioPreviewDetailsInvestmentFocusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
            screenPortfolioPreviewDetailsInvestmentFocusBinding = null;
        }
        String str11 = m12700smithersCeaDx_A7;
        screenPortfolioPreviewDetailsInvestmentFocusBinding.detailsEntry.detailsEntryTitle.setText(str11);
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding2 = this.detailsCardExpandedInvestmentFocus;
        if (screenPortfolioPreviewDetailsInvestmentFocusBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
            screenPortfolioPreviewDetailsInvestmentFocusBinding2 = null;
        }
        screenPortfolioPreviewDetailsInvestmentFocusBinding2.detailsEntry.detailsEntryTitle.setText(str11);
        Unit unit6 = Unit.INSTANCE;
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding inflate12 = ScreenPortfolioPreviewDetailsCustomisationThematicBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate12, "inflate(...)");
        this.detailsCardCollapsedCustomisationThematic = inflate12;
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding inflate13 = ScreenPortfolioPreviewDetailsCustomisationThematicBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate13, "inflate(...)");
        this.detailsCardExpandedCustomisationThematic = inflate13;
        String m12700smithersCeaDx_A8 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17893xbd07ee3d(), new MfSParam[0]);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding = this.detailsCardCollapsedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding = null;
        }
        String str12 = m12700smithersCeaDx_A8;
        screenPortfolioPreviewDetailsCustomisationThematicBinding.detailsEntry.detailsEntryTitle.setText(str12);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding2 = this.detailsCardExpandedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding2 = null;
        }
        screenPortfolioPreviewDetailsCustomisationThematicBinding2.detailsEntry.detailsEntryTitle.setText(str12);
        Unit unit7 = Unit.INSTANCE;
        String m12700smithersCeaDx_A9 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17894x259f2f8b(), new MfSParam[0]);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding3 = this.detailsCardCollapsedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding3 = null;
        }
        String str13 = m12700smithersCeaDx_A9;
        screenPortfolioPreviewDetailsCustomisationThematicBinding3.detailsEntry.detailsEntryText.setText(str13);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding4 = this.detailsCardExpandedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding4 = null;
        }
        screenPortfolioPreviewDetailsCustomisationThematicBinding4.detailsEntry.detailsEntryText.setText(str13);
        Unit unit8 = Unit.INSTANCE;
        Pair pair2 = TuplesKt.to(TagView.Style.Tip.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16011getPortfolioTagThematicJxLJQgU(), new MfSParam[0]));
        TagView.Style.Tip tip = (TagView.Style.Tip) pair2.component1();
        String str14 = (String) pair2.component2();
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding5 = this.detailsCardCollapsedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding5 = null;
        }
        TagView tagView3 = screenPortfolioPreviewDetailsCustomisationThematicBinding5.detailsEntry.detailsEntryTag;
        Intrinsics.checkNotNull(tagView3);
        tagView3.setVisibility(0);
        TagView.Style.Tip tip2 = tip;
        tagView3.setStyle(tip2);
        String str15 = str14;
        tagView3.setText(str15);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding6 = this.detailsCardExpandedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding6 = null;
        }
        TagView tagView4 = screenPortfolioPreviewDetailsCustomisationThematicBinding6.detailsEntry.detailsEntryTag;
        Intrinsics.checkNotNull(tagView4);
        tagView4.setVisibility(0);
        tagView4.setStyle(tip2);
        tagView4.setText(str15);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding7 = this.detailsCardCollapsedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding7 = null;
        }
        LinearLayout root9 = screenPortfolioPreviewDetailsCustomisationThematicBinding7.getRoot();
        Intrinsics.checkNotNullExpressionValue(root9, "getRoot(...)");
        root9.setVisibility(8);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding8 = this.detailsCardExpandedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding8 = null;
        }
        LinearLayout root10 = screenPortfolioPreviewDetailsCustomisationThematicBinding8.getRoot();
        Intrinsics.checkNotNullExpressionValue(root10, "getRoot(...)");
        root10.setVisibility(8);
        int i4 = WhenMappings.$EnumSwitchMapping$1[component.getInvestmentStyle().ordinal()];
        if (i4 == 1) {
            pair = TuplesKt.to(TagView.Style.Neutral.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16002getPortfolioTagCashJxLJQgU(), new MfSParam[0]));
        } else if (i4 == 2) {
            pair = TuplesKt.to(TagView.Style.Neutral.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16003getPortfolioTagClassicJxLJQgU(), new MfSParam[0]));
        } else if (i4 == 3) {
            pair = TuplesKt.to(TagView.Style.Esg.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16004getPortfolioTagEsgJxLJQgU(), new MfSParam[0]));
        } else if (i4 == 4) {
            pair = TuplesKt.to(TagView.Style.Neutral.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16003getPortfolioTagClassicJxLJQgU(), new MfSParam[0]));
        } else {
            if (i4 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(TagView.Style.Neutral.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16003getPortfolioTagClassicJxLJQgU(), new MfSParam[0]));
        }
        TagView.Style style = (TagView.Style) pair.component1();
        String str16 = (String) pair.component2();
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding3 = this.detailsCardCollapsedInvestmentFocus;
        if (screenPortfolioPreviewDetailsInvestmentFocusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
            screenPortfolioPreviewDetailsInvestmentFocusBinding3 = null;
        }
        TagView tagView5 = screenPortfolioPreviewDetailsInvestmentFocusBinding3.detailsEntry.detailsEntryTag;
        Intrinsics.checkNotNull(tagView5);
        tagView5.setVisibility(0);
        tagView5.setStyle(style);
        String str17 = str16;
        tagView5.setText(str17);
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding4 = this.detailsCardExpandedInvestmentFocus;
        if (screenPortfolioPreviewDetailsInvestmentFocusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
            screenPortfolioPreviewDetailsInvestmentFocusBinding4 = null;
        }
        TagView tagView6 = screenPortfolioPreviewDetailsInvestmentFocusBinding4.detailsEntry.detailsEntryTag;
        Intrinsics.checkNotNull(tagView6);
        tagView6.setVisibility(0);
        tagView6.setStyle(style);
        tagView6.setText(str17);
        ScreenPortfolioPreviewDetailsSelectableEntryBinding inflate14 = ScreenPortfolioPreviewDetailsSelectableEntryBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate14, "inflate(...)");
        if (component instanceof VMPortfolioRecommendationPreview) {
            VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = (VMPortfolioRecommendationPreview) component;
            List<Product> alternativeProducts = vMPortfolioRecommendationPreview.getAlternativeProducts();
            final Product product = component.getProduct();
            if (alternativeProducts.size() > 1 && product != null) {
                str4 = "detailsCardCollapsedInvestmentFocus";
                inflate14.detailsEntryTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17854getWizardComponentPortfolioPreviewGIASelectTypeJxLJQgU(), new MfSParam[0]));
                SelectionDetailedView selectionDetailedView = inflate14.detailsEntrySelector;
                SelectionDetailedView.setText$default(selectionDetailedView, vMPortfolioRecommendationPreview.getProductLabels(product).getFirst(), null, null, 6, null);
                viewBinding = null;
                SelectionBaseView.showChevron$default(selectionDetailedView, false, 1, null);
                selectionDetailedView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewDetails$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Function1.this.invoke(product);
                    }
                });
                LinearLayout root11 = inflate14.getRoot();
                Intrinsics.checkNotNullExpressionValue(root11, "getRoot(...)");
                root11.setVisibility(0);
            } else {
                str4 = "detailsCardCollapsedInvestmentFocus";
                viewBinding = null;
                LinearLayout root12 = inflate14.getRoot();
                Intrinsics.checkNotNullExpressionValue(root12, "getRoot(...)");
                root12.setVisibility(8);
            }
            Unit unit9 = Unit.INSTANCE;
        } else {
            str4 = "detailsCardCollapsedInvestmentFocus";
            viewBinding = null;
        }
        this.detailsCardExpandedManagementType = inflate14;
        LinearLayout linearLayout = binding.detailsCardContentCollapsed;
        linearLayout.removeAllViews();
        View[] viewArr = new View[2];
        ViewBinding viewBinding3 = this.detailsCardCollapsedDescription;
        if (viewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
            viewBinding3 = viewBinding;
        }
        LinearLayout root13 = viewBinding3.getRoot();
        Intrinsics.checkNotNullExpressionValue(root13, "getRoot(...)");
        viewArr[0] = root13;
        ViewBinding viewBinding4 = this.detailsCardCollapsedBeneficiary;
        if (viewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedBeneficiary");
            viewBinding4 = viewBinding;
        }
        LinearLayout root14 = viewBinding4.getRoot();
        Intrinsics.checkNotNullExpressionValue(root14, "getRoot(...)");
        viewArr[1] = root14;
        linearLayout.addView(init$getBlock(binding, viewArr));
        ViewBinding viewBinding5 = this.detailsCardCollapsedInvestmentAllocation;
        if (viewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentAllocation");
            viewBinding5 = viewBinding;
        }
        linearLayout.addView(viewBinding5.getRoot());
        ViewBinding viewBinding6 = this.detailsCardCollapsedInvestmentFocus;
        if (viewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str4);
            viewBinding6 = viewBinding;
        }
        linearLayout.addView(viewBinding6.getRoot());
        ViewBinding viewBinding7 = this.detailsCardCollapsedCustomisationThematic;
        if (viewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedCustomisationThematic");
            viewBinding7 = viewBinding;
        }
        linearLayout.addView(viewBinding7.getRoot());
        Unit unit10 = Unit.INSTANCE;
        LinearLayout linearLayout2 = binding.detailsCardContentExpanded;
        linearLayout2.removeAllViews();
        View[] viewArr2 = new View[5];
        ViewBinding viewBinding8 = this.detailsCardExpandedDescription;
        if (viewBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str3);
            viewBinding8 = viewBinding;
        }
        LinearLayout root15 = viewBinding8.getRoot();
        Intrinsics.checkNotNullExpressionValue(root15, "getRoot(...)");
        viewArr2[0] = root15;
        ViewBinding viewBinding9 = this.detailsCardExpandedBeneficiary;
        if (viewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            viewBinding9 = viewBinding;
        }
        LinearLayout root16 = viewBinding9.getRoot();
        Intrinsics.checkNotNullExpressionValue(root16, "getRoot(...)");
        viewArr2[1] = root16;
        ViewBinding viewBinding10 = this.detailsCardExpandedTimeHorizon;
        if (viewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedTimeHorizon");
            viewBinding10 = viewBinding;
        }
        LinearLayout root17 = viewBinding10.getRoot();
        Intrinsics.checkNotNullExpressionValue(root17, "getRoot(...)");
        viewArr2[2] = root17;
        ViewBinding viewBinding11 = this.detailsCardExpandedInitialContribution;
        if (viewBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInitialContribution");
            viewBinding11 = viewBinding;
        }
        LinearLayout root18 = viewBinding11.getRoot();
        Intrinsics.checkNotNullExpressionValue(root18, "getRoot(...)");
        viewArr2[3] = root18;
        ViewBinding viewBinding12 = this.detailsCardExpandedMonthlyContribution;
        if (viewBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedMonthlyContribution");
            viewBinding12 = viewBinding;
        }
        LinearLayout root19 = viewBinding12.getRoot();
        Intrinsics.checkNotNullExpressionValue(root19, "getRoot(...)");
        viewArr2[4] = root19;
        linearLayout2.addView(init$getBlock(binding, viewArr2));
        ViewBinding viewBinding13 = this.detailsCardExpandedInvestmentAllocation;
        if (viewBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentAllocation");
            viewBinding13 = viewBinding;
        }
        linearLayout2.addView(viewBinding13.getRoot());
        ViewBinding viewBinding14 = this.detailsCardExpandedInvestmentFocus;
        if (viewBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
            viewBinding14 = viewBinding;
        }
        linearLayout2.addView(viewBinding14.getRoot());
        ViewBinding viewBinding15 = this.detailsCardExpandedCustomisationThematic;
        if (viewBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedCustomisationThematic");
            viewBinding15 = viewBinding;
        }
        linearLayout2.addView(viewBinding15.getRoot());
        ViewBinding viewBinding16 = this.detailsCardExpandedManagementType;
        if (viewBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedManagementType");
            viewBinding2 = viewBinding;
        } else {
            viewBinding2 = viewBinding16;
        }
        linearLayout2.addView(viewBinding2.getRoot());
        Unit unit11 = Unit.INSTANCE;
        FrameLayout detailsCardContent = binding.detailsCardContent;
        Intrinsics.checkNotNullExpressionValue(detailsCardContent, "detailsCardContent");
        LinearLayout detailsCardContentCollapsed = binding.detailsCardContentCollapsed;
        Intrinsics.checkNotNullExpressionValue(detailsCardContentCollapsed, "detailsCardContentCollapsed");
        LinearLayout detailsCardContentExpanded = binding.detailsCardContentExpanded;
        Intrinsics.checkNotNullExpressionValue(detailsCardContentExpanded, "detailsCardContentExpanded");
        LinkSimple portfolioPreviewCollapsableHeaderCTA = binding.detailsHeader.portfolioPreviewCollapsableHeaderCTA;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
        showLess(detailsCardContent, detailsCardContentCollapsed, detailsCardContentExpanded, portfolioPreviewCollapsableHeaderCTA);
    }

    private static final LinearLayout init$getBlock(ScreenPortfolioPreviewDetailsBinding screenPortfolioPreviewDetailsBinding, View... viewArr) {
        ScreenPortfolioPreviewDetailsBlockBinding inflate = ScreenPortfolioPreviewDetailsBlockBinding.inflate(LayoutInflater.from(screenPortfolioPreviewDetailsBinding.getRoot().getContext()));
        for (View view : viewArr) {
            inflate.getRoot().addView(view);
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void select(final ScreenPortfolioPreviewDetailsBinding binding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, final Function0<? extends Fragment> pageFragment) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        Intrinsics.checkNotNullParameter(pageFragment, "pageFragment");
        String smithers = MfS.INSTANCE.smithers(getPortfolioDescriptionKey(portfolioPreviewState.getInvestmentAllocation(), portfolioPreviewState.getInvestmentStyle(), Long.valueOf(portfolioPreviewState.getRisk()), portfolioPreviewState.getComplexity()), new MfSParam[0]);
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding = this.detailsCardCollapsedDescription;
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding = null;
        if (screenPortfolioPreviewDetailsEntryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedDescription");
            screenPortfolioPreviewDetailsEntryBinding = null;
        }
        String str = smithers;
        screenPortfolioPreviewDetailsEntryBinding.detailsEntryText.setText(str);
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding2 = this.detailsCardExpandedDescription;
        if (screenPortfolioPreviewDetailsEntryBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedDescription");
            screenPortfolioPreviewDetailsEntryBinding2 = null;
        }
        screenPortfolioPreviewDetailsEntryBinding2.detailsEntryText.setText(str);
        int i = WhenMappings.$EnumSwitchMapping$1[portfolioPreviewState.getInvestmentStyle().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    String smithers2 = MfS.INSTANCE.smithers("portfolio.esg.rating.score.P" + portfolioPreviewState.getRisk(), new MfSParam[0]);
                    Context context = binding.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Spannable spanEntries = isNotAttached.setSpanEntries(context, smithers2 + StringUtils.SPACE + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15640getPortfolioEsgRatingTextJxLJQgU(), new MfSParam[0]), new SpanEntry(smithers2, Integer.valueOf(R.color.TextLabelPositive), true, false, false, 24, null));
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding2 = this.detailsCardCollapsedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding2 = null;
                    }
                    Spannable spannable = spanEntries;
                    screenPortfolioPreviewDetailsInvestmentFocusBinding2.detailsEntry.detailsEntryText.setText(spannable);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding3 = this.detailsCardExpandedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding3 = null;
                    }
                    screenPortfolioPreviewDetailsInvestmentFocusBinding3.detailsEntry.detailsEntryText.setText(spannable);
                    String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15639getPortfolioEsgRatingFooterJxLJQgU(), new MfSParam[0]);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding4 = this.detailsCardCollapsedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding4 = null;
                    }
                    String str2 = m12700smithersCeaDx_A;
                    screenPortfolioPreviewDetailsInvestmentFocusBinding4.detailsEntryEsgImpactFooter.esgFooter.setText(str2);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding5 = this.detailsCardExpandedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding5 = null;
                    }
                    screenPortfolioPreviewDetailsInvestmentFocusBinding5.detailsEntryEsgImpactFooter.esgFooter.setText(str2);
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewDetails$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PortfolioPreviewDetails.select$lambda$36(ScreenPortfolioPreviewDetailsBinding.this, pageFragment, view);
                        }
                    };
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding6 = this.detailsCardCollapsedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding6 = null;
                    }
                    screenPortfolioPreviewDetailsInvestmentFocusBinding6.detailsEntryEsgImpactFooter.esgRatingFooter.setOnClickListener(onClickListener);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding7 = this.detailsCardExpandedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding7 = null;
                    }
                    screenPortfolioPreviewDetailsInvestmentFocusBinding7.detailsEntryEsgImpactFooter.esgRatingFooter.setOnClickListener(onClickListener);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding8 = this.detailsCardCollapsedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding8 = null;
                    }
                    LinearLayout root = screenPortfolioPreviewDetailsInvestmentFocusBinding8.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    root.setVisibility(0);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding9 = this.detailsCardExpandedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding9 = null;
                    }
                    LinearLayout root2 = screenPortfolioPreviewDetailsInvestmentFocusBinding9.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                    root2.setVisibility(0);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding10 = this.detailsCardCollapsedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding10 = null;
                    }
                    ConstraintLayout root3 = screenPortfolioPreviewDetailsInvestmentFocusBinding10.detailsEntryEsgImpactFooter.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                    root3.setVisibility(0);
                    ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding11 = this.detailsCardExpandedInvestmentFocus;
                    if (screenPortfolioPreviewDetailsInvestmentFocusBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                        screenPortfolioPreviewDetailsInvestmentFocusBinding11 = null;
                    }
                    ConstraintLayout root4 = screenPortfolioPreviewDetailsInvestmentFocusBinding11.detailsEntryEsgImpactFooter.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
                    root4.setVisibility(0);
                } else if (i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17892xe56cb9dc(), new MfSParam[0]);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding12 = this.detailsCardCollapsedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding12 = null;
            }
            String str3 = m12700smithersCeaDx_A2;
            screenPortfolioPreviewDetailsInvestmentFocusBinding12.detailsEntry.detailsEntryText.setText(str3);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding13 = this.detailsCardExpandedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding13 = null;
            }
            screenPortfolioPreviewDetailsInvestmentFocusBinding13.detailsEntry.detailsEntryText.setText(str3);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding14 = this.detailsCardCollapsedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding14 = null;
            }
            LinearLayout root5 = screenPortfolioPreviewDetailsInvestmentFocusBinding14.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            root5.setVisibility(0);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding15 = this.detailsCardExpandedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding15 = null;
            }
            LinearLayout root6 = screenPortfolioPreviewDetailsInvestmentFocusBinding15.getRoot();
            Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
            root6.setVisibility(0);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding16 = this.detailsCardCollapsedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding16 = null;
            }
            ConstraintLayout root7 = screenPortfolioPreviewDetailsInvestmentFocusBinding16.detailsEntryEsgImpactFooter.getRoot();
            Intrinsics.checkNotNullExpressionValue(root7, "getRoot(...)");
            root7.setVisibility(8);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding17 = this.detailsCardExpandedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding17 = null;
            }
            ConstraintLayout root8 = screenPortfolioPreviewDetailsInvestmentFocusBinding17.detailsEntryEsgImpactFooter.getRoot();
            Intrinsics.checkNotNullExpressionValue(root8, "getRoot(...)");
            root8.setVisibility(8);
        } else {
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17891x1c8bfbc3(), new MfSParam[0]);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding18 = this.detailsCardCollapsedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding18 = null;
            }
            String str4 = m12700smithersCeaDx_A3;
            screenPortfolioPreviewDetailsInvestmentFocusBinding18.detailsEntry.detailsEntryText.setText(str4);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding19 = this.detailsCardExpandedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding19 = null;
            }
            screenPortfolioPreviewDetailsInvestmentFocusBinding19.detailsEntry.detailsEntryText.setText(str4);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding20 = this.detailsCardCollapsedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding20 = null;
            }
            LinearLayout root9 = screenPortfolioPreviewDetailsInvestmentFocusBinding20.getRoot();
            Intrinsics.checkNotNullExpressionValue(root9, "getRoot(...)");
            root9.setVisibility(0);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding21 = this.detailsCardExpandedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding21 = null;
            }
            LinearLayout root10 = screenPortfolioPreviewDetailsInvestmentFocusBinding21.getRoot();
            Intrinsics.checkNotNullExpressionValue(root10, "getRoot(...)");
            root10.setVisibility(0);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding22 = this.detailsCardCollapsedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding22 = null;
            }
            ConstraintLayout root11 = screenPortfolioPreviewDetailsInvestmentFocusBinding22.detailsEntryEsgImpactFooter.getRoot();
            Intrinsics.checkNotNullExpressionValue(root11, "getRoot(...)");
            root11.setVisibility(8);
            ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding23 = this.detailsCardExpandedInvestmentFocus;
            if (screenPortfolioPreviewDetailsInvestmentFocusBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
                screenPortfolioPreviewDetailsInvestmentFocusBinding23 = null;
            }
            ConstraintLayout root12 = screenPortfolioPreviewDetailsInvestmentFocusBinding23.detailsEntryEsgImpactFooter.getRoot();
            Intrinsics.checkNotNullExpressionValue(root12, "getRoot(...)");
            root12.setVisibility(8);
        }
        boolean isEmpty = portfolioPreviewState.getSelectedThemes().isEmpty();
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding = this.detailsCardCollapsedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding = null;
        }
        LinearLayout root13 = screenPortfolioPreviewDetailsCustomisationThematicBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root13, "getRoot(...)");
        root13.setVisibility(!isEmpty ? 0 : 8);
        ScreenPortfolioPreviewDetailsCustomisationThematicBinding screenPortfolioPreviewDetailsCustomisationThematicBinding2 = this.detailsCardExpandedCustomisationThematic;
        if (screenPortfolioPreviewDetailsCustomisationThematicBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedCustomisationThematic");
            screenPortfolioPreviewDetailsCustomisationThematicBinding2 = null;
        }
        LinearLayout root14 = screenPortfolioPreviewDetailsCustomisationThematicBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root14, "getRoot(...)");
        root14.setVisibility(isEmpty ? 8 : 0);
        VMPortfolioPreview.SustainabilityUiState invoke = portfolioPreviewState.getGetSustainabilityUiState().invoke();
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding24 = this.detailsCardCollapsedInvestmentFocus;
        if (screenPortfolioPreviewDetailsInvestmentFocusBinding24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardCollapsedInvestmentFocus");
            screenPortfolioPreviewDetailsInvestmentFocusBinding24 = null;
        }
        NotificationView detailsEntryAlert = screenPortfolioPreviewDetailsInvestmentFocusBinding24.detailsEntryAlert;
        Intrinsics.checkNotNullExpressionValue(detailsEntryAlert, "detailsEntryAlert");
        setupSustainabilityAlert(invoke, detailsEntryAlert);
        ScreenPortfolioPreviewDetailsInvestmentFocusBinding screenPortfolioPreviewDetailsInvestmentFocusBinding25 = this.detailsCardExpandedInvestmentFocus;
        if (screenPortfolioPreviewDetailsInvestmentFocusBinding25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInvestmentFocus");
        } else {
            screenPortfolioPreviewDetailsInvestmentFocusBinding = screenPortfolioPreviewDetailsInvestmentFocusBinding25;
        }
        NotificationView detailsEntryAlert2 = screenPortfolioPreviewDetailsInvestmentFocusBinding.detailsEntryAlert;
        Intrinsics.checkNotNullExpressionValue(detailsEntryAlert2, "detailsEntryAlert");
        setupSustainabilityAlert(invoke, detailsEntryAlert2);
        setupInvestmentInfo(portfolioPreviewState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void select$lambda$36(ScreenPortfolioPreviewDetailsBinding screenPortfolioPreviewDetailsBinding, Function0 function0, View view) {
        Context context = screenPortfolioPreviewDetailsBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15638getPortfolioEsgRatingDisclaimerTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15637getPortfolioEsgRatingDisclaimerTextJxLJQgU(), new MfSParam[0]));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty((Fragment) function0.invoke()), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewDetails$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    private final void setupSustainabilityAlert(VMPortfolioPreview.SustainabilityUiState state, NotificationView alert) {
        boolean z;
        NotificationView notificationView = alert;
        if (state.getAlertLabel() == null || state.getAlertStyle() == null || state.getListener() == null) {
            z = false;
        } else {
            NotificationView.setStyle$default(alert, state.getAlertStyle(), false, false, 6, null);
            alert.setText(state.getAlertLabel());
            final Function1<View, Unit> listener = state.getListener();
            alert.setFullCardClick(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewDetails$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(view);
                }
            });
            z = true;
        }
        notificationView.setVisibility(z ? 0 : 8);
    }

    private final String getPortfolioDescriptionKey(InvestmentAllocationEntity investmentAllocation, InvestmentStyle investmentStyle, Long riskLevel, Long complexity) {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$1[investmentStyle.ordinal()];
        String str2 = "";
        if (i != 1) {
            str = ".classic";
            if (i != 2) {
                if (i == 3) {
                    str = ".esg";
                } else if (i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            str = "";
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[investmentAllocation.ordinal()];
        if (i2 == 1) {
            str2 = ".fixed";
        } else if (i2 != 2 && i2 != 3 && i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "wizard.component.portfolioPreview.portfolio.P" + riskLevel + "C" + complexity + str + str2 + ".description";
    }

    private final void setupInvestmentInfo(VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding = this.detailsCardExpandedTimeHorizon;
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding2 = null;
        if (screenPortfolioPreviewDetailsEntryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedTimeHorizon");
            screenPortfolioPreviewDetailsEntryBinding = null;
        }
        PortfolioType portfolioType = portfolioPreviewState.getPortfolioType();
        int i = portfolioType == null ? -1 : WhenMappings.$EnumSwitchMapping$2[portfolioType.ordinal()];
        if (i == 1 || i == 2) {
            screenPortfolioPreviewDetailsEntryBinding.detailsEntryTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17791getWizardComponentPortfolioPreviewEditRetirementAgeJxLJQgU(), new MfSParam[0]));
            screenPortfolioPreviewDetailsEntryBinding.detailsEntryText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17876getWizardComponentPortfolioPreviewLabelRetirementAgeJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.RetirementAge.INSTANCE, portfolioPreviewState.getTimeHorizon())));
        } else {
            screenPortfolioPreviewDetailsEntryBinding.detailsEntryTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17793getWizardComponentPortfolioPreviewEditTimeHorizonJxLJQgU(), new MfSParam[0]));
            screenPortfolioPreviewDetailsEntryBinding.detailsEntryText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17792getWizardComponentPortfolioPreviewEditTimeJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.TimeHorizon.INSTANCE, portfolioPreviewState.getTimeHorizon())));
        }
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding3 = this.detailsCardExpandedInitialContribution;
        if (screenPortfolioPreviewDetailsEntryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedInitialContribution");
            screenPortfolioPreviewDetailsEntryBinding3 = null;
        }
        screenPortfolioPreviewDetailsEntryBinding3.detailsEntryTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17789x46312374(), new MfSParam[0]));
        screenPortfolioPreviewDetailsEntryBinding3.detailsEntryText.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, portfolioPreviewState.getInitialAmount(), false, null, 6, null));
        ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding4 = this.detailsCardExpandedMonthlyContribution;
        if (screenPortfolioPreviewDetailsEntryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsCardExpandedMonthlyContribution");
        } else {
            screenPortfolioPreviewDetailsEntryBinding2 = screenPortfolioPreviewDetailsEntryBinding4;
        }
        screenPortfolioPreviewDetailsEntryBinding2.detailsEntryTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17790xe3921dbd(), new MfSParam[0]));
        screenPortfolioPreviewDetailsEntryBinding2.detailsEntryText.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, portfolioPreviewState.getMonthlyContribution(), false, null, 6, null));
    }
}
