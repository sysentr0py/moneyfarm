package com.moneyfarm.sections.newproductintro.detail.data;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardListItem;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FaqList;
import com.moneyfarm.ui.InfoMediumCard;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ProductIntroUtils.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013J\u001c\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001dJ[\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b&\u0010'J\"\u0010(\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015J\"\u0010)\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015J\u000e\u0010*\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/J\u0018\u00100\u001a\u0004\u0018\u0001012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00102\u001a\u000203J\u001e\u00104\u001a\u0004\u0018\u0001052\u0006\u0010\u001f\u001a\u00020\u00192\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000107J\n\u00108\u001a\u00020\u0019*\u00020\u0013J\u001e\u00109\u001a\u00020:2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010;\u001a\u00020<2\u0006\u00102\u001a\u000203J\u0012\u0010=\u001a\u00020\u0017*\u00020>2\u0006\u0010?\u001a\u00020\u0019¨\u0006@"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroUtils;", "", "<init>", "()V", "getInfoMediumCardItemCheck", "Lcom/moneyfarm/ui/InfoMediumCard$Item;", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoMediumCardItemCheck-8oVXiN0", "(Ljava/lang/String;)Lcom/moneyfarm/ui/InfoMediumCard$Item;", "getInfoBarDiscretionary", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InfoBarData;", "mode", "Lcom/moneyfarm/ds/components/InfoBar$Mode;", "getInfoBarXo", "getInfoBarAdviceAndExecution", "getRepricingFeesSectionDiscretionary", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCards;", "type", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "ctaCallback", "Lkotlin/Function1;", "Landroid/view/View;", "", "getRepricingFeesSectionDiscretionaryTitle", "", "getRepricingFeesSectionDiscretionaryActionCard", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "onLinkClick", "Lkotlin/Function0;", "getFeesSectionDiscretionaryCard", "header", "cardTitle", "cardSubtitle", "cardBullet1", "cardBullet2", "cardBullet3", "ctaLabel", "getFeesSectionDiscretionaryCard-vco3xEo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCards;", "getFeesSectionXo", "getFeesSectionAdviceAndExecution", "getFeesSectionIsaCash", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$FeesTable;", "getInvestmentChoices", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardsSlider;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "getFAQs", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Faqs;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "getHighlightedSection", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$HighlightMediumCards;", "cards", "", "toBookACallReason", "getConsultantCardXoGB", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCardItem;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "showDistributionInfoSheet", "Landroidx/fragment/app/FragmentActivity;", "markdown", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroUtils {
    public static final int $stable = 0;
    public static final ProductIntroUtils INSTANCE = new ProductIntroUtils();

    /* compiled from: ProductIntroUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ProductIntroType.values().length];
            try {
                iArr[ProductIntroType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductIntroType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductIntroType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductIntroType.PIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductIntroType.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductIntroType.SIPPv2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductIntroType.GIA_XO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductIntroType.ISA_XO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductIntroType.ISA_CASH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductIntroType.LIFE_INSURANCE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ProductIntroUtils() {
    }

    /* renamed from: getInfoMediumCardItemCheck-8oVXiN0, reason: not valid java name */
    private final InfoMediumCard.Item m19957getInfoMediumCardItemCheck8oVXiN0(String titleKey) {
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(titleKey, new MfSParam[0]);
        IconInterface m11299constructorimpl = Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"));
        return new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(m11299constructorimpl), R.color.InterfaceFeedbackPositiveRegular, 8, m12700smithersCeaDx_A, null, 16, null);
    }

    public static /* synthetic */ ProductIntro.InfoBarData getInfoBarDiscretionary$default(ProductIntroUtils productIntroUtils, InfoBar.Mode mode, int i, Object obj) {
        if ((i & 1) != 0) {
            mode = InfoBar.Mode.Default.INSTANCE;
        }
        return productIntroUtils.getInfoBarDiscretionary(mode);
    }

    public final ProductIntro.InfoBarData getInfoBarDiscretionary(InfoBar.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new ProductIntro.InfoBarData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16270getProductIntroCommonInfoDiscretionaryTitleJxLJQgU(), new MfSParam[0]), InfoBar.Style.FEEDBACK_TIP, mode);
    }

    public static /* synthetic */ ProductIntro.InfoBarData getInfoBarXo$default(ProductIntroUtils productIntroUtils, InfoBar.Mode mode, int i, Object obj) {
        if ((i & 1) != 0) {
            mode = InfoBar.Mode.Default.INSTANCE;
        }
        return productIntroUtils.getInfoBarXo(mode);
    }

    public final ProductIntro.InfoBarData getInfoBarXo(InfoBar.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new ProductIntro.InfoBarData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16271getProductIntroCommonInfoExecutionOnlyTitleJxLJQgU(), new MfSParam[0]), InfoBar.Style.FEEDBACK_TIP, mode);
    }

    public static /* synthetic */ ProductIntro.InfoBarData getInfoBarAdviceAndExecution$default(ProductIntroUtils productIntroUtils, InfoBar.Mode mode, int i, Object obj) {
        if ((i & 1) != 0) {
            mode = InfoBar.Mode.Default.INSTANCE;
        }
        return productIntroUtils.getInfoBarAdviceAndExecution(mode);
    }

    public final ProductIntro.InfoBarData getInfoBarAdviceAndExecution(InfoBar.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new ProductIntro.InfoBarData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16269getProductIntroCommonInfoAdviceAndExecutionTitleJxLJQgU(), new MfSParam[0]), InfoBar.Style.FEEDBACK_TIP, mode);
    }

    public final ProductIntro.MediumCards getRepricingFeesSectionDiscretionary(ProductIntroType type, Function1<? super View, Unit> ctaCallback) {
        String m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU;
        String m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU;
        String m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU;
        String m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU;
        String m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU;
        String m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ctaCallback, "ctaCallback");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU();
                break;
            case 2:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16447getProductIntroFeesTitleIsaDiscretionaryJxLJQgU();
                break;
            case 3:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16448getProductIntroFeesTitleJisaDiscretionaryJxLJQgU();
                break;
            case 4:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16456getProductIntroFeesTitlePipDiscretionaryJxLJQgU();
                break;
            case 5:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16457getProductIntroFeesTitleSippDiscretionaryJxLJQgU();
                break;
            case 6:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16458getProductIntroFeesTitleSippDiscretionaryV2JxLJQgU();
                break;
            default:
                throw new IllegalArgumentException("Unhandled product intro type: " + type + ". Check your code!");
        }
        String str = m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU;
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 4) {
            m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16444getProductIntroFeesCardTitlePipDiscretionaryJxLJQgU();
            m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16438getProductIntroFeesCardTextPipDiscretionaryJxLJQgU();
            m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16417getProductIntroFeesCardBullet1PipDiscretionaryJxLJQgU();
            m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16423getProductIntroFeesCardBullet2PipDiscretionaryJxLJQgU();
            m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16429getProductIntroFeesCardBullet3PipDiscretionaryJxLJQgU();
        } else {
            m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU();
            m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU();
            m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU();
            m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU();
            m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU();
        }
        return INSTANCE.m19956getFeesSectionDiscretionaryCardvco3xEo(str, m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU, m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU, m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU, m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU, m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU, MfSSmithersKey.INSTANCE.m16430getProductIntroFeesCardCtaDiscretionaryJxLJQgU(), ctaCallback);
    }

    public final String getRepricingFeesSectionDiscretionaryTitle(ProductIntroType type) {
        String m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU();
                break;
            case 2:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16447getProductIntroFeesTitleIsaDiscretionaryJxLJQgU();
                break;
            case 3:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16448getProductIntroFeesTitleJisaDiscretionaryJxLJQgU();
                break;
            case 4:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16456getProductIntroFeesTitlePipDiscretionaryJxLJQgU();
                break;
            case 5:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16457getProductIntroFeesTitleSippDiscretionaryJxLJQgU();
                break;
            case 6:
                m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16458getProductIntroFeesTitleSippDiscretionaryV2JxLJQgU();
                break;
            default:
                throw new IllegalArgumentException("Unhandled product intro type: " + type + ". Check your code!");
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(m16445getProductIntroFeesTitleGiaDiscretionaryJxLJQgU, new MfSParam[0]);
    }

    public final ActionCardRow getRepricingFeesSectionDiscretionaryActionCard(ProductIntroType type, Function0<Unit> onLinkClick) {
        String m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU;
        String m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU;
        String m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU;
        String m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU;
        String m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 4) {
            m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16444getProductIntroFeesCardTitlePipDiscretionaryJxLJQgU();
            m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16438getProductIntroFeesCardTextPipDiscretionaryJxLJQgU();
            m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16417getProductIntroFeesCardBullet1PipDiscretionaryJxLJQgU();
            m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16423getProductIntroFeesCardBullet2PipDiscretionaryJxLJQgU();
            m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16429getProductIntroFeesCardBullet3PipDiscretionaryJxLJQgU();
        } else {
            m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU();
            m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU();
            m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU();
            m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU();
            m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU();
        }
        return new ActionCardRow(new ActionCardInteraction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16430getProductIntroFeesCardCtaDiscretionaryJxLJQgU(), new MfSParam[0]), onLinkClick), null, new ActionCardTitle.Medium(MfS.INSTANCE.m12700smithersCeaDx_A(m16439getProductIntroFeesCardTitleDiscretionaryJxLJQgU, new MfSParam[0]), false, 2, null), MfS.INSTANCE.m12700smithersCeaDx_A(m16433getProductIntroFeesCardTextDiscretionaryJxLJQgU, new MfSParam[0]), null, CollectionsKt.listOf((Object[]) new ActionCardListItem[]{ProductUtils.INSTANCE.m11246toListItemCheck8oVXiN0(m16412getProductIntroFeesCardBullet1DiscretionaryJxLJQgU), ProductUtils.INSTANCE.m11246toListItemCheck8oVXiN0(m16418getProductIntroFeesCardBullet2DiscretionaryJxLJQgU), ProductUtils.INSTANCE.m11246toListItemCheck8oVXiN0(m16424getProductIntroFeesCardBullet3DiscretionaryJxLJQgU)}), null, 82, null);
    }

    /* renamed from: getFeesSectionDiscretionaryCard-vco3xEo, reason: not valid java name */
    private final ProductIntro.MediumCards m19956getFeesSectionDiscretionaryCardvco3xEo(String header, String cardTitle, String cardSubtitle, String cardBullet1, String cardBullet2, String cardBullet3, String ctaLabel, final Function1<? super View, Unit> ctaCallback) {
        return new ProductIntro.MediumCards(MfS.INSTANCE.m12700smithersCeaDx_A(header, new MfSParam[0]), CollectionsKt.listOf(new ProductIntro.MediumCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(cardTitle, new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(cardSubtitle, new MfSParam[0]), null, new InfoMediumCard.CallToAction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(ctaLabel, new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroUtils.getFeesSectionDiscretionaryCard_vco3xEo$lambda$3(Function1.this, view);
            }
        }, 2, null), CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{m19957getInfoMediumCardItemCheck8oVXiN0(cardBullet1), m19957getInfoMediumCardItemCheck8oVXiN0(cardBullet2), m19957getInfoMediumCardItemCheck8oVXiN0(cardBullet3)}), null, 36, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFeesSectionDiscretionaryCard_vco3xEo$lambda$3(Function1 function1, View view) {
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
    }

    public final ProductIntro.MediumCards getFeesSectionXo(ProductIntroType type, final Function1<? super View, Unit> ctaCallback) {
        String m12700smithersCeaDx_A;
        String m12700smithersCeaDx_A2;
        String m12700smithersCeaDx_A3;
        String m12700smithersCeaDx_A4;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ctaCallback, "ctaCallback");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 7) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16593getProductIntroGiaExecutionOnlyFeesTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16576getProductIntroGiaExecutionOnlyFeesCardTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16575getProductIntroGiaExecutionOnlyFeesCardTextJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16574getProductIntroGiaExecutionOnlyFeesCardCtaJxLJQgU(), new MfSParam[0]);
        } else if (i == 8) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16651getProductIntroIsaExecutionOnlyFeesTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16636getProductIntroIsaExecutionOnlyFeesCardTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16635getProductIntroIsaExecutionOnlyFeesCardTextJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16634getProductIntroIsaExecutionOnlyFeesCardCtaJxLJQgU(), new MfSParam[0]);
        } else {
            throw new IllegalArgumentException("Unhandled product intro type: " + type + ". Check your code!");
        }
        return new ProductIntro.MediumCards(m12700smithersCeaDx_A, CollectionsKt.listOf(new ProductIntro.MediumCardItem(m12700smithersCeaDx_A2, null, null, new InfoMediumCard.CallToAction.Link(m12700smithersCeaDx_A4, false, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroUtils.getFeesSectionXo$lambda$5$lambda$4(Function1.this, view);
            }
        }, 2, null), CollectionsKt.listOf(new InfoMediumCard.Item(null, 0, 0, m12700smithersCeaDx_A3, null, 22, null)), null, 38, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFeesSectionXo$lambda$5$lambda$4(Function1 function1, View view) {
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
    }

    public final ProductIntro.MediumCards getFeesSectionAdviceAndExecution(ProductIntroType type, final Function1<? super View, Unit> ctaCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ctaCallback, "ctaCallback");
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 9) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16571getProductIntroGiaAdviceAndExecutionFeesTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16564getProductIntroGiaAdviceAndExecutionFeesCardTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16563getProductIntroGiaAdviceAndExecutionFeesCardTextJxLJQgU(), new MfSParam[0]);
            return new ProductIntro.MediumCards(m12700smithersCeaDx_A, CollectionsKt.listOf(new ProductIntro.MediumCardItem(m12700smithersCeaDx_A2, null, null, new InfoMediumCard.CallToAction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16562getProductIntroGiaAdviceAndExecutionFeesCardCtaJxLJQgU(), new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductIntroUtils.getFeesSectionAdviceAndExecution$lambda$7$lambda$6(Function1.this, view);
                }
            }, 2, null), CollectionsKt.listOf(new InfoMediumCard.Item(null, 0, 0, m12700smithersCeaDx_A3, null, 22, null)), null, 38, null)));
        }
        throw new IllegalArgumentException("Unhandled product intro type: " + type + ". Check your code!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFeesSectionAdviceAndExecution$lambda$7$lambda$6(Function1 function1, View view) {
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
    }

    public final ProductIntro.FeesTable getFeesSectionIsaCash(ProductIntroType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type != ProductIntroType.ISA_CASH) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return new ProductIntro.FeesTable(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16632getProductIntroIsaCashRatesTitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ProductIntro.FeesTable.Entry[]{new ProductIntro.FeesTable.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16624getProductIntroIsaCashRatesItem1TitleJxLJQgU(), new MfSParam[0]), getFeesSectionIsaCash$lambda$9$takeIfValid(MfSSmithersKey.INSTANCE.m16623getProductIntroIsaCashRatesItem1SubtitleJxLJQgU()), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16625getProductIntroIsaCashRatesItem1ValueJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0])))), new ProductIntro.FeesTable.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16627getProductIntroIsaCashRatesItem2TitleJxLJQgU(), new MfSParam[0]), getFeesSectionIsaCash$lambda$9$takeIfValid(MfSSmithersKey.INSTANCE.m16626getProductIntroIsaCashRatesItem2SubtitleJxLJQgU()), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16628getProductIntroIsaCashRatesItem2ValueJxLJQgU(), new MfSParam[0])), new ProductIntro.FeesTable.Entry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16630getProductIntroIsaCashRatesItem3TitleJxLJQgU(), new MfSParam[0]), getFeesSectionIsaCash$lambda$9$takeIfValid(MfSSmithersKey.INSTANCE.m16629getProductIntroIsaCashRatesItem3SubtitleJxLJQgU()), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16631getProductIntroIsaCashRatesItem3ValueJxLJQgU(), new MfSParam[0]))}));
    }

    private static final String getFeesSectionIsaCash$lambda$9$takeIfValid(String str) {
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]);
        if (m12700smithersCeaDx_A.length() <= 0 || Intrinsics.areEqual(m12700smithersCeaDx_A, str)) {
            return null;
        }
        return m12700smithersCeaDx_A;
    }

    public final ProductIntro.SmallCardsSlider getInvestmentChoices(ProductIntroType type, PlatformEntity platform) {
        String m12700smithersCeaDx_A;
        List listOf;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
                if (i == 1) {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16619getProductIntroInvestmentChoicesTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
                    listOf = CollectionsKt.listOf((Object[]) new ProductIntro.SmallCardItem[]{getInvestmentChoices$lambda$10$managementStyle(), getInvestmentChoices$lambda$10$thematicInvesting(), getInvestmentChoices$lambda$10$investmentFocus()});
                    break;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16619getProductIntroInvestmentChoicesTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
                    listOf = CollectionsKt.listOfNotNull((Object[]) new ProductIntro.SmallCardItem[]{getInvestmentChoices$lambda$10$thematicInvesting(), getInvestmentChoices$lambda$10$investmentFocus(), getInvestmentChoices$lambda$10$liquidityPlus()});
                    break;
                }
            case 2:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16619getProductIntroInvestmentChoicesTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
                listOf = CollectionsKt.listOf((Object[]) new ProductIntro.SmallCardItem[]{getInvestmentChoices$lambda$10$managementStyle(), getInvestmentChoices$lambda$10$thematicInvesting(), getInvestmentChoices$lambda$10$investmentFocus()});
                break;
            case 3:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16619getProductIntroInvestmentChoicesTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
                listOf = CollectionsKt.listOf((Object[]) new ProductIntro.SmallCardItem[]{getInvestmentChoices$lambda$10$managementStyle(), getInvestmentChoices$lambda$10$investmentFocus()});
                break;
            case 4:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16619getProductIntroInvestmentChoicesTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
                listOf = CollectionsKt.listOf(getInvestmentChoices$lambda$10$investmentFocusPIP());
                break;
            case 5:
            case 6:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16619getProductIntroInvestmentChoicesTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
                listOf = CollectionsKt.listOf((Object[]) new ProductIntro.SmallCardItem[]{getInvestmentChoices$lambda$10$managementStyle(), getInvestmentChoices$lambda$10$investmentFocus()});
                break;
            case 7:
                int i2 = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
                if (i2 == 1) {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16620getProductIntroInvestmentChoicesTitleShareInvestingJxLJQgU(), new MfSParam[0]);
                    listOf = CollectionsKt.listOf((Object[]) new ProductIntro.SmallCardItem[]{getInvestmentChoices$lambda$10$stocks(), getInvestmentChoices$lambda$10$etfs(), getInvestmentChoices$lambda$10$mutualFunds()});
                    break;
                } else {
                    if (i2 == 2) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            case 8:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16620getProductIntroInvestmentChoicesTitleShareInvestingJxLJQgU(), new MfSParam[0]);
                listOf = CollectionsKt.listOf((Object[]) new ProductIntro.SmallCardItem[]{getInvestmentChoices$lambda$10$stocks(), getInvestmentChoices$lambda$10$etfs(), getInvestmentChoices$lambda$10$mutualFunds()});
                break;
            case 9:
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16618getProductIntroInvestmentChoicesTitleAdviceExecutionJxLJQgU(), new MfSParam[0]);
                listOf = CollectionsKt.listOf(getInvestmentChoices$lambda$10$certificatesAndBonds());
                break;
            case 10:
            case 11:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new ProductIntro.SmallCardsSlider(m12700smithersCeaDx_A, listOf);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$etfs() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16598getProductIntroInvestmentChoicesEtfsTitleShareInvestingJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16597xb1461648(), new MfSParam[0]), 0, null, null);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$investmentFocus() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16603x1cfa33b1(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16601x635eebcd(), new MfSParam[0]), com.moneyfarm.R.drawable.ic_product_intro_investment_focus, null, null);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$investmentFocusPIP() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16604x1b136132(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16602xdde06396(), new MfSParam[0]), com.moneyfarm.R.drawable.ic_product_intro_investment_focus, null, null);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$liquidityPlus() {
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.CreateCashInvestmentStylePortfolio())) {
            return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16607x174e1358(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16606x23403234(), new MfSParam[0]), com.moneyfarm.R.drawable.ic_product_intro_liquidity_plus, null, null);
        }
        return null;
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$managementStyle() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16610xf455ff5a(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16609x877394b6(), new MfSParam[0]), com.moneyfarm.R.drawable.ic_product_intro_management_style, null, null);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$mutualFunds() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16612xdf9c1e1e(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16611x45f74742(), new MfSParam[0]), 0, null, null);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$stocks() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16614x6fc795a3(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16613x4b0a4707(), new MfSParam[0]), 0, null, null);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$thematicInvesting() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16617xfd5db5d0(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16616x7f7a1aac(), new MfSParam[0]), com.moneyfarm.R.drawable.ic_product_intro_themes, null, null);
    }

    private static final ProductIntro.SmallCardItem getInvestmentChoices$lambda$10$certificatesAndBonds() {
        return new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16596x5464f3aa(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16595xc06a4186(), new MfSParam[0]), 0, null, null);
    }

    public final ProductIntro.Faqs getFAQs(final ProductIntroType type, final Trackers trackers) {
        String fAQs$lambda$17$sharedHeader;
        List listOf;
        FaqList.Item.ReadMore fAQs$lambda$17$sharedReadMore;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16376getProductIntroFaqsQuestion1ManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16343getProductIntroFaqsAnswer1ManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16386getProductIntroFaqsQuestion2ManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16353getProductIntroFaqsAnswer2ManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16396getProductIntroFaqsQuestion3ManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16363getProductIntroFaqsAnswer3ManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 2:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16377getProductIntroFaqsQuestion1ManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16344getProductIntroFaqsAnswer1ManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16387getProductIntroFaqsQuestion2ManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16354getProductIntroFaqsAnswer2ManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16397getProductIntroFaqsQuestion3ManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16364getProductIntroFaqsAnswer3ManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 3:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16378getProductIntroFaqsQuestion1ManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16345getProductIntroFaqsAnswer1ManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16388getProductIntroFaqsQuestion2ManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16355getProductIntroFaqsAnswer2ManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16398getProductIntroFaqsQuestion3ManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16365getProductIntroFaqsAnswer3ManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 4:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16380getProductIntroFaqsQuestion1ManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16347getProductIntroFaqsAnswer1ManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16390getProductIntroFaqsQuestion2ManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16357getProductIntroFaqsAnswer2ManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16400getProductIntroFaqsQuestion3ManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16367getProductIntroFaqsAnswer3ManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 5:
            case 6:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16381getProductIntroFaqsQuestion1ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16348getProductIntroFaqsAnswer1ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16391getProductIntroFaqsQuestion2ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16358getProductIntroFaqsAnswer2ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16401getProductIntroFaqsQuestion3ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16368getProductIntroFaqsAnswer3ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 7:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16382getProductIntroFaqsQuestion1ShareInvestingGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16349getProductIntroFaqsAnswer1ShareInvestingGiaJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16392getProductIntroFaqsQuestion2ShareInvestingGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16359getProductIntroFaqsAnswer2ShareInvestingGiaJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16402getProductIntroFaqsQuestion3ShareInvestingGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16369getProductIntroFaqsAnswer3ShareInvestingGiaJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 8:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16383getProductIntroFaqsQuestion1ShareInvestingIsaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16350getProductIntroFaqsAnswer1ShareInvestingIsaJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16393getProductIntroFaqsQuestion2ShareInvestingIsaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16360getProductIntroFaqsAnswer2ShareInvestingIsaJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16403getProductIntroFaqsQuestion3ShareInvestingIsaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16370getProductIntroFaqsAnswer3ShareInvestingIsaJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 9:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16374getProductIntroFaqsQuestion1AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16341getProductIntroFaqsAnswer1AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16384getProductIntroFaqsQuestion2AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16351getProductIntroFaqsAnswer2AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16394getProductIntroFaqsQuestion3AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16361getProductIntroFaqsAnswer3AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), 3), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16404getProductIntroFaqsQuestion4AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16371getProductIntroFaqsAnswer4AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), 4), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16405getProductIntroFaqsQuestion5AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16372getProductIntroFaqsAnswer5AdviceExecutionGiaJxLJQgU(), new MfSParam[0]), 5)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 10:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16375getProductIntroFaqsQuestion1IsaCashJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16342getProductIntroFaqsAnswer1IsaCashJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16385getProductIntroFaqsQuestion2IsaCashJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16352getProductIntroFaqsAnswer2IsaCashJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16395getProductIntroFaqsQuestion3IsaCashJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16362getProductIntroFaqsAnswer3IsaCashJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = getFAQs$lambda$17$sharedReadMore(trackers, type);
                break;
            case 11:
                fAQs$lambda$17$sharedHeader = getFAQs$lambda$17$sharedHeader();
                listOf = CollectionsKt.listOf((Object[]) new FaqList.Item.Faq[]{getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16379xf0d86a35(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16346getProductIntroFaqsAnswer1ManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), 1), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16389xb9d96176(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16356getProductIntroFaqsAnswer2ManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), 2), getFAQs$lambda$17$faqItem(trackers, type, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16399x82da58b7(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16366getProductIntroFaqsAnswer3ManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), 3)});
                fAQs$lambda$17$sharedReadMore = new FaqList.Item.ReadMore(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16406getProductIntroFaqsReadMoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16409getProductIntroFaqsReadMoreLinkLifeInsuranceJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit fAQs$lambda$17$lambda$13;
                        fAQs$lambda$17$lambda$13 = ProductIntroUtils.getFAQs$lambda$17$lambda$13(Trackers.this, type);
                        return fAQs$lambda$17$lambda$13;
                    }
                });
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listOf) {
            if (!StringsKt.isBlank(((FaqList.Item.Faq) obj).getLabel())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            return new ProductIntro.Faqs(fAQs$lambda$17$sharedHeader, CollectionsKt.plus((Collection<? extends FaqList.Item.ReadMore>) arrayList2, fAQs$lambda$17$sharedReadMore));
        }
        return null;
    }

    private static final String getFAQs$lambda$17$sharedHeader() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16411getProductIntroFaqsTitleJxLJQgU(), new MfSParam[0]);
    }

    private static final FaqList.Item.ReadMore getFAQs$lambda$17$sharedReadMore(final Trackers trackers, final ProductIntroType productIntroType) {
        return new FaqList.Item.ReadMore(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16406getProductIntroFaqsReadMoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16407getProductIntroFaqsReadMoreLinkJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit fAQs$lambda$17$sharedReadMore$lambda$11;
                fAQs$lambda$17$sharedReadMore$lambda$11 = ProductIntroUtils.getFAQs$lambda$17$sharedReadMore$lambda$11(Trackers.this, productIntroType);
                return fAQs$lambda$17$sharedReadMore$lambda$11;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFAQs$lambda$17$sharedReadMore$lambda$11(Trackers trackers, ProductIntroType productIntroType) {
        trackers.trackEvent(new TrackableEvent.ProductDetailsFaqMoreStarted(productIntroType));
        return Unit.INSTANCE;
    }

    private static final FaqList.Item.Faq getFAQs$lambda$17$faqItem(final Trackers trackers, final ProductIntroType productIntroType, String str, String str2, final int i) {
        return new FaqList.Item.Faq(str, str2, new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit fAQs$lambda$17$faqItem$lambda$12;
                fAQs$lambda$17$faqItem$lambda$12 = ProductIntroUtils.getFAQs$lambda$17$faqItem$lambda$12(Trackers.this, productIntroType, i);
                return fAQs$lambda$17$faqItem$lambda$12;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFAQs$lambda$17$faqItem$lambda$12(Trackers trackers, ProductIntroType productIntroType, int i) {
        trackers.trackEvent(new TrackableEvent.ProductDetailsFaqItemStarted(productIntroType, i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFAQs$lambda$17$lambda$13(Trackers trackers, ProductIntroType productIntroType) {
        trackers.trackEvent(new TrackableEvent.ProductDetailsFaqMoreStarted(productIntroType));
        return Unit.INSTANCE;
    }

    public final ProductIntro.HighlightMediumCards getHighlightedSection(String header, List<? extends Object> cards) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(cards, "cards");
        if (cards.isEmpty()) {
            return null;
        }
        List<? extends Object> list = cards;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Object obj : list) {
                if (!(obj instanceof ProductIntro.MediumCardItem) && !(obj instanceof ActionCardRow)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        }
        return new ProductIntro.HighlightMediumCards(header, cards);
    }

    public final String toBookACallReason(ProductIntroType productIntroType) {
        Intrinsics.checkNotNullParameter(productIntroType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()]) {
            case 1:
                return Product.GiaDiscretionary.getKey();
            case 2:
                return Product.IsaDiscretionary.getKey();
            case 3:
                return Product.JisaDiscretionary.getKey();
            case 4:
                return Product.PipDiscretionary.getKey();
            case 5:
            case 6:
                return Product.SIPPDiscretionary.getKey();
            case 7:
                return Product.GiaExecutionOnly.getKey();
            case 8:
                return Product.IsaExecutionOnly.getKey();
            case 9:
                return Product.GiaAdviceAndExecution.getKey();
            case 10:
                return Product.IsaCash.getKey();
            case 11:
                return Product.LifeInsuranceDiscretionary.getKey();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final ProductIntro.MediumCardItem getConsultantCardXoGB(final ProductIntroType type, final AppRouter appRouter, final Trackers trackers) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        ProductUtils.MediumCardUiData consultantCardXo = ProductUtils.INSTANCE.getConsultantCardXo(new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit consultantCardXoGB$lambda$19;
                consultantCardXoGB$lambda$19 = ProductIntroUtils.getConsultantCardXoGB$lambda$19(Trackers.this, type, appRouter, (View) obj);
                return consultantCardXoGB$lambda$19;
            }
        });
        return new ProductIntro.MediumCardItem(consultantCardXo.getTitle(), consultantCardXo.getSubtitle(), consultantCardXo.getIllustration(), consultantCardXo.getCta(), consultantCardXo.getCardListItems(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getConsultantCardXoGB$lambda$19(Trackers trackers, ProductIntroType productIntroType, AppRouter appRouter, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        trackers.trackEvent(new TrackableEvent.ProductDetailsConsultantStarted(productIntroType));
        AppRouter.navigateTo$default(appRouter, it.getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.ProductDetail, null, INSTANCE.toBookACallReason(productIntroType), false, 10, null), false, 4, null);
        return Unit.INSTANCE;
    }

    public final void showDistributionInfoSheet(FragmentActivity fragmentActivity, String markdown) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        BottomSheetContent text = new BottomSheetContent(fragmentActivity).setHeader(null).setText(markdown);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(supportFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }
}
