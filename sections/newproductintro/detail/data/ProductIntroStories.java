package com.moneyfarm.sections.newproductintro.detail.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.ui.StoryCardsSlider;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroStories.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroStories;", "", "<init>", "()V", "fromIntroType", "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "type", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", InvestmentTypeKt.GIA_KEY, "giaAdviceAndExecution", "giaXo", InvestmentTypeKt.ISA_KEY, "isaXo", InvestmentTypeKt.JISA_KEY, InvestmentTypeKt.PIP_KEY, InvestmentTypeKt.SIPP_KEY, "lifeInsurance", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroStories {
    public static final int $stable = 0;
    public static final ProductIntroStories INSTANCE = new ProductIntroStories();

    /* compiled from: ProductIntroStories.kt */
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
                iArr[ProductIntroType.GIA_XO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductIntroType.ISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductIntroType.ISA_CASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductIntroType.ISA_XO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductIntroType.JISA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductIntroType.PIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductIntroType.SIPP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductIntroType.SIPPv2.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 10;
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

    private ProductIntroStories() {
    }

    public final List<StoryCardsSlider.StoryCardItem> fromIntroType(ProductIntroType type, PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(platform, "platform");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return gia(platform);
            case 2:
                return giaXo(platform);
            case 3:
                return isa();
            case 4:
                return null;
            case 5:
                return isaXo();
            case 6:
                return jisa();
            case 7:
                return pip();
            case 8:
            case 9:
                return sipp();
            case 10:
                return giaAdviceAndExecution(platform);
            case 11:
                return lifeInsurance();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final List<StoryCardsSlider.StoryCardItem> gia(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_1_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16686getProductIntroSliderItem1TitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_1_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17059getStoriesItem1MarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_2_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16695getProductIntroSliderItem2TitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_2_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17068getStoriesItem2MarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_3_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16704getProductIntroSliderItem3TitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_3_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17077getStoriesItem3MarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_4_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16713getProductIntroSliderItem4TitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_4_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17086getStoriesItem4MarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, 16, null)});
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_1_it, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16686getProductIntroSliderItem1TitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_1_it, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17059getStoriesItem1MarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_2_it, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16695getProductIntroSliderItem2TitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_2_it, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17068getStoriesItem2MarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_3_it, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16704getProductIntroSliderItem3TitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_3_it, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17077getStoriesItem3MarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }

    public final List<StoryCardsSlider.StoryCardItem> giaAdviceAndExecution(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_aae_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16685getProductIntroSliderItem1TitleAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_aae_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17058getStoriesItem1MarkdownAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_aae_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16694getProductIntroSliderItem2TitleAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_aae_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17067getStoriesItem2MarkdownAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_aae_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16703getProductIntroSliderItem3TitleAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_aae_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17076getStoriesItem3MarkdownAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_aae_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16712getProductIntroSliderItem4TitleAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_aae_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17085getStoriesItem4MarkdownAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_aae_5, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16719getProductIntroSliderItem5TitleAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_aae_5, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17092getStoriesItem5MarkdownAdviceExecutionGiaJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }

    public final List<StoryCardsSlider.StoryCardItem> giaXo(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_xo_1_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16692getProductIntroSliderItem1TitleShareInvestingGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_xo_1_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17065getStoriesItem1MarkdownShareInvestingGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_xo_2_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16701getProductIntroSliderItem2TitleShareInvestingGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_xo_2_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17074getStoriesItem2MarkdownShareInvestingGiaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_gia_xo_3_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16710getProductIntroSliderItem3TitleShareInvestingGiaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_gia_xo_3_gb, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17083getStoriesItem3MarkdownShareInvestingGiaJxLJQgU(), new MfSParam[0]), null, 16, null)});
        }
        if (i == 2) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<StoryCardsSlider.StoryCardItem> isa() {
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_isa_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16687getProductIntroSliderItem1TitleManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_isa_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17060getStoriesItem1MarkdownManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_isa_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16696getProductIntroSliderItem2TitleManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_isa_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17069getStoriesItem2MarkdownManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_isa_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16705getProductIntroSliderItem3TitleManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_isa_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17078getStoriesItem3MarkdownManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_isa_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16714getProductIntroSliderItem4TitleManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_isa_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17087getStoriesItem4MarkdownManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }

    public final List<StoryCardsSlider.StoryCardItem> isaXo() {
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_isa_xo_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16693getProductIntroSliderItem1TitleShareInvestingIsaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_isa_xo_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17066getStoriesItem1MarkdownShareInvestingIsaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_isa_xo_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16702getProductIntroSliderItem2TitleShareInvestingIsaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_isa_xo_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17075getStoriesItem2MarkdownShareInvestingIsaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_isa_xo_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16711getProductIntroSliderItem3TitleShareInvestingIsaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_isa_xo_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17084getStoriesItem3MarkdownShareInvestingIsaJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }

    public final List<StoryCardsSlider.StoryCardItem> jisa() {
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_jisa_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16688getProductIntroSliderItem1TitleManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_jisa_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17061getStoriesItem1MarkdownManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_jisa_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16697getProductIntroSliderItem2TitleManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_jisa_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17070getStoriesItem2MarkdownManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_jisa_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16706getProductIntroSliderItem3TitleManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_jisa_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17079getStoriesItem3MarkdownManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_jisa_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16715getProductIntroSliderItem4TitleManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_jisa_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17088getStoriesItem4MarkdownManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }

    public final List<StoryCardsSlider.StoryCardItem> pip() {
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_pip_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16690getProductIntroSliderItem1TitleManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_pip_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17063getStoriesItem1MarkdownManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_pip_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16699getProductIntroSliderItem2TitleManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_pip_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17072getStoriesItem2MarkdownManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_pip_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16708getProductIntroSliderItem3TitleManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_pip_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17081getStoriesItem3MarkdownManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_pip_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16717getProductIntroSliderItem4TitleManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_pip_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17090getStoriesItem4MarkdownManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }

    public final List<StoryCardsSlider.StoryCardItem> sipp() {
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_sipp_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16691getProductIntroSliderItem1TitleManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_sipp_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17064getStoriesItem1MarkdownManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_sipp_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16700getProductIntroSliderItem2TitleManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_sipp_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17073getStoriesItem2MarkdownManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_sipp_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16709getProductIntroSliderItem3TitleManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_sipp_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17082getStoriesItem3MarkdownManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_sipp_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16718getProductIntroSliderItem4TitleManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), R.drawable.ic_story_sipp_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17091getStoriesItem4MarkdownManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }

    public final List<StoryCardsSlider.StoryCardItem> lifeInsurance() {
        return CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_life_insurance_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16689xf3627988(), new MfSParam[0]), R.drawable.ic_story_life_insurance_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17062getStoriesItem1MarkdownManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_life_insurance_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16698xb64ee2e7(), new MfSParam[0]), R.drawable.ic_story_life_insurance_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17071getStoriesItem2MarkdownManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_life_insurance_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16707x793b4c46(), new MfSParam[0]), R.drawable.ic_story_life_insurance_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17080getStoriesItem3MarkdownManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_life_insurance_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16716x3c27b5a5(), new MfSParam[0]), R.drawable.ic_story_life_insurance_4, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17089getStoriesItem4MarkdownManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_life_insurance_5, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16720xff141f04(), new MfSParam[0]), R.drawable.ic_story_life_insurance_5, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17093getStoriesItem5MarkdownManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(R.drawable.ic_story_life_insurance_6, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16721xc2008863(), new MfSParam[0]), R.drawable.ic_story_life_insurance_6, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17094getStoriesItem6MarkdownManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), null, 16, null)});
    }
}
