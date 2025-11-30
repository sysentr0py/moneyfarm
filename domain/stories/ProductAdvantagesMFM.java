package com.moneyfarm.domain.stories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.StoryCardsSlider;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductAdvantagesMFM.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005H\u0002J\u001a\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005H\u0002J\u001a\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005H\u0002J\u001a\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005H\u0002¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/stories/ProductAdvantagesMFM;", "", "<init>", "()V", "getProductStories", "Lkotlin/Pair;", "", "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "productType", "Lcom/moneyfarm/data/enum/PortfolioType;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "getStoryAdvantagesGIA", "getStoryAdvantagesISA", "getStoryAdvantagesJISA", "getStoryAdvantagesPIP", "getStoryAdvantagesSIPP", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ProductAdvantagesMFM {
    public static final int $stable = 0;
    public static final ProductAdvantagesMFM INSTANCE = new ProductAdvantagesMFM();

    /* compiled from: ProductAdvantagesMFM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PortfolioType.values().length];
            try {
                iArr[PortfolioType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PortfolioType.PIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PortfolioType.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ProductAdvantagesMFM() {
    }

    public final Pair<String, List<StoryCardsSlider.StoryCardItem>> getProductStories(PortfolioType productType, PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
        if (i == 1) {
            return getStoryAdvantagesGIA(platform);
        }
        if (i == 2) {
            return getStoryAdvantagesISA();
        }
        if (i == 3) {
            return getStoryAdvantagesJISA();
        }
        if (i == 4) {
            return getStoryAdvantagesPIP();
        }
        if (i != 5) {
            return null;
        }
        return getStoryAdvantagesSIPP();
    }

    private static final int getStoryAdvantagesGIA$getPreviewIllustration(PlatformEntity platformEntity, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$1[platformEntity.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (i == 0) {
                return R.drawable.ic_preview_advantages_gia_uk_1;
            }
            if (i == 1) {
                return R.drawable.ic_preview_advantages_gia_uk_2;
            }
            if (i == 2) {
                return R.drawable.ic_preview_advantages_gia_uk_3;
            }
            throw new IllegalArgumentException("Preview index " + i + " is not supported for GIA Advantages " + platformEntity + " preview");
        }
        if (i == 0) {
            return R.drawable.ic_preview_advantages_gia_it_1;
        }
        if (i == 1) {
            return R.drawable.ic_preview_advantages_gia_it_2;
        }
        if (i == 2) {
            return R.drawable.ic_preview_advantages_gia_it_3;
        }
        if (i == 3) {
            return R.drawable.ic_preview_advantages_gia_it_4;
        }
        throw new IllegalArgumentException("Preview index " + i + " is not supported for GIA Advantages " + platformEntity + " preview");
    }

    private static final int getStoryAdvantagesGIA$getStoryIllustration(PlatformEntity platformEntity, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$1[platformEntity.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (i == 0) {
                return R.drawable.ic_story_advantages_gia_uk_1;
            }
            if (i == 1) {
                return R.drawable.ic_story_advantages_gia_uk_2;
            }
            if (i == 2) {
                return R.drawable.ic_story_advantages_gia_uk_3;
            }
            throw new IllegalArgumentException("Story index " + i + " is not supported for GIA Advantages " + platformEntity + " story");
        }
        if (i == 0) {
            return R.drawable.ic_story_advantages_gia_it_1;
        }
        if (i == 1) {
            return R.drawable.ic_story_advantages_gia_it_2;
        }
        if (i == 2) {
            return R.drawable.ic_story_advantages_gia_it_3;
        }
        if (i == 3) {
            return R.drawable.ic_story_advantages_gia_it_4;
        }
        throw new IllegalArgumentException("Story index " + i + " is not supported for GIA Advantages " + platformEntity + " story");
    }

    private final Pair<String, List<StoryCardsSlider.StoryCardItem>> getStoryAdvantagesGIA(PlatformEntity platform) {
        StoryCardsSlider.StoryCardItem storyCardItem;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17773getWizardComponentPortfolioPreviewAdvantagesGiaTitleJxLJQgU(), new MfSParam[0]);
        StoryCardsSlider.StoryCardItem[] storyCardItemArr = new StoryCardsSlider.StoryCardItem[4];
        storyCardItemArr[0] = new StoryCardsSlider.StoryCardItem(getStoryAdvantagesGIA$getPreviewIllustration(platform, 0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16072getPreviewAdvantagesGiaStep1TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesGIA$getStoryIllustration(platform, 0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17095getStoryAdvantagesGiaStep1MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        storyCardItemArr[1] = new StoryCardsSlider.StoryCardItem(getStoryAdvantagesGIA$getPreviewIllustration(platform, 1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16073getPreviewAdvantagesGiaStep2TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesGIA$getStoryIllustration(platform, 1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17096getStoryAdvantagesGiaStep2MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        storyCardItemArr[2] = new StoryCardsSlider.StoryCardItem(getStoryAdvantagesGIA$getPreviewIllustration(platform, 2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16074getPreviewAdvantagesGiaStep3TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesGIA$getStoryIllustration(platform, 2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17097getStoryAdvantagesGiaStep3MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
        if (i == 1) {
            storyCardItem = new StoryCardsSlider.StoryCardItem(getStoryAdvantagesGIA$getPreviewIllustration(platform, 3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16075getPreviewAdvantagesGiaStep4TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesGIA$getStoryIllustration(platform, 3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17098getStoryAdvantagesGiaStep4MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            storyCardItem = null;
        }
        storyCardItemArr[3] = storyCardItem;
        return new Pair<>(m12700smithersCeaDx_A, CollectionsKt.listOfNotNull((Object[]) storyCardItemArr));
    }

    private static final int getStoryAdvantagesISA$getPreviewIllustration$0(int i) {
        if (i == 0) {
            return R.drawable.ic_preview_advantages_isa_1;
        }
        if (i == 1) {
            return R.drawable.ic_preview_advantages_isa_2;
        }
        if (i == 2) {
            return R.drawable.ic_preview_advantages_isa_3;
        }
        if (i == 3) {
            return R.drawable.ic_preview_advantages_isa_4;
        }
        throw new IllegalArgumentException("Preview index " + i + " is not supported for ISA Advantages preview");
    }

    private static final int getStoryAdvantagesISA$getStoryIllustration$1(int i) {
        if (i == 0) {
            return R.drawable.ic_story_advantages_isa_1;
        }
        if (i == 1) {
            return R.drawable.ic_story_advantages_isa_2;
        }
        if (i == 2) {
            return R.drawable.ic_story_advantages_isa_3;
        }
        if (i == 3) {
            return R.drawable.ic_story_advantages_isa_4;
        }
        throw new IllegalArgumentException("Story index " + i + " is not supported for ISA Advantages story");
    }

    private final Pair<String, List<StoryCardsSlider.StoryCardItem>> getStoryAdvantagesISA() {
        return new Pair<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17774getWizardComponentPortfolioPreviewAdvantagesIsaTitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(getStoryAdvantagesISA$getPreviewIllustration$0(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16076getPreviewAdvantagesIsaStep1TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesISA$getStoryIllustration$1(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17106getStoryAdvantagesIsaStep1MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesISA$getPreviewIllustration$0(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16077getPreviewAdvantagesIsaStep2TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesISA$getStoryIllustration$1(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17107getStoryAdvantagesIsaStep2MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesISA$getPreviewIllustration$0(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16078getPreviewAdvantagesIsaStep3TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesISA$getStoryIllustration$1(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17108getStoryAdvantagesIsaStep3MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesISA$getPreviewIllustration$0(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16079getPreviewAdvantagesIsaStep4TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesISA$getStoryIllustration$1(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17109getStoryAdvantagesIsaStep4MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null)}));
    }

    private static final int getStoryAdvantagesJISA$getPreviewIllustration$2(int i) {
        if (i == 0) {
            return R.drawable.ic_preview_advantages_jisa_1;
        }
        if (i == 1) {
            return R.drawable.ic_preview_advantages_jisa_2;
        }
        if (i == 2) {
            return R.drawable.ic_preview_advantages_jisa_3;
        }
        if (i == 3) {
            return R.drawable.ic_preview_advantages_jisa_4;
        }
        throw new IllegalArgumentException("Preview index " + i + " is not supported for JISA Advantages preview");
    }

    private static final int getStoryAdvantagesJISA$getStoryIllustration$3(int i) {
        if (i == 0) {
            return R.drawable.ic_story_advantages_jisa_1;
        }
        if (i == 1) {
            return R.drawable.ic_story_advantages_jisa_2;
        }
        if (i == 2) {
            return R.drawable.ic_story_advantages_jisa_3;
        }
        if (i == 3) {
            return R.drawable.ic_story_advantages_jisa_4;
        }
        throw new IllegalArgumentException("Story index " + i + " is not supported for JISA Advantages story");
    }

    private final Pair<String, List<StoryCardsSlider.StoryCardItem>> getStoryAdvantagesJISA() {
        return new Pair<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17775getWizardComponentPortfolioPreviewAdvantagesJisaTitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(getStoryAdvantagesJISA$getPreviewIllustration$2(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16080getPreviewAdvantagesJisaStep1TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesJISA$getStoryIllustration$3(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17110getStoryAdvantagesJisaStep1MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesJISA$getPreviewIllustration$2(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16081getPreviewAdvantagesJisaStep2TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesJISA$getStoryIllustration$3(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17111getStoryAdvantagesJisaStep2MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesJISA$getPreviewIllustration$2(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16082getPreviewAdvantagesJisaStep3TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesJISA$getStoryIllustration$3(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17112getStoryAdvantagesJisaStep3MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesJISA$getPreviewIllustration$2(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16083getPreviewAdvantagesJisaStep4TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesJISA$getStoryIllustration$3(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17113getStoryAdvantagesJisaStep4MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null)}));
    }

    private static final int getStoryAdvantagesPIP$getPreviewIllustration$4(int i) {
        if (i == 0) {
            return R.drawable.ic_preview_advantages_pip_1;
        }
        if (i == 1) {
            return R.drawable.ic_preview_advantages_pip_2;
        }
        if (i == 2) {
            return R.drawable.ic_preview_advantages_pip_3;
        }
        if (i == 3) {
            return R.drawable.ic_preview_advantages_pip_4;
        }
        throw new IllegalArgumentException("Preview index " + i + " is not supported for PIP Advantages preview");
    }

    private static final int getStoryAdvantagesPIP$getStoryIllustration$5(int i) {
        if (i == 0) {
            return R.drawable.ic_story_advantages_pip_1;
        }
        if (i == 1) {
            return R.drawable.ic_story_advantages_pip_2;
        }
        if (i == 2) {
            return R.drawable.ic_story_advantages_pip_3;
        }
        if (i == 3) {
            return R.drawable.ic_story_advantages_pip_4;
        }
        throw new IllegalArgumentException("Story index " + i + " is not supported for PIP Advantages story");
    }

    private final Pair<String, List<StoryCardsSlider.StoryCardItem>> getStoryAdvantagesPIP() {
        return new Pair<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17777getWizardComponentPortfolioPreviewAdvantagesPipTitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(getStoryAdvantagesPIP$getPreviewIllustration$4(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16090getPreviewAdvantagesPipStep1TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesPIP$getStoryIllustration$5(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17120getStoryAdvantagesPipStep1MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesPIP$getPreviewIllustration$4(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16091getPreviewAdvantagesPipStep2TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesPIP$getStoryIllustration$5(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17121getStoryAdvantagesPipStep2MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesPIP$getPreviewIllustration$4(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16092getPreviewAdvantagesPipStep3TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesPIP$getStoryIllustration$5(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17122getStoryAdvantagesPipStep3MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesPIP$getPreviewIllustration$4(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16093getPreviewAdvantagesPipStep4TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesPIP$getStoryIllustration$5(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17123getStoryAdvantagesPipStep4MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null)}));
    }

    private static final int getStoryAdvantagesSIPP$getPreviewIllustration$6(int i) {
        if (i == 0) {
            return R.drawable.ic_preview_advantages_sipp_1;
        }
        if (i == 1) {
            return R.drawable.ic_preview_advantages_sipp_2;
        }
        if (i == 2) {
            return R.drawable.ic_preview_advantages_sipp_3;
        }
        if (i == 3) {
            return R.drawable.ic_preview_advantages_sipp_4;
        }
        if (i == 4) {
            return R.drawable.ic_preview_advantages_sipp_5;
        }
        throw new IllegalArgumentException("Preview index " + i + " is not supported for SIPP Advantages preview");
    }

    private static final int getStoryAdvantagesSIPP$getStoryIllustration$7(int i) {
        if (i == 0) {
            return R.drawable.ic_story_advantages_sipp_1;
        }
        if (i == 1) {
            return R.drawable.ic_story_advantages_sipp_2;
        }
        if (i == 2) {
            return R.drawable.ic_story_advantages_sipp_3;
        }
        if (i == 3) {
            return R.drawable.ic_story_advantages_sipp_4;
        }
        if (i == 4) {
            return R.drawable.ic_story_advantages_sipp_5;
        }
        throw new IllegalArgumentException("Story index " + i + " is not supported for SIPP Advantages story");
    }

    private final Pair<String, List<StoryCardsSlider.StoryCardItem>> getStoryAdvantagesSIPP() {
        return new Pair<>(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17778getWizardComponentPortfolioPreviewAdvantagesSippTitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new StoryCardsSlider.StoryCardItem[]{new StoryCardsSlider.StoryCardItem(getStoryAdvantagesSIPP$getPreviewIllustration$6(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16094getPreviewAdvantagesSippStep1TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesSIPP$getStoryIllustration$7(0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17124getStoryAdvantagesSippStep1MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesSIPP$getPreviewIllustration$6(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16095getPreviewAdvantagesSippStep2TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesSIPP$getStoryIllustration$7(1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17125getStoryAdvantagesSippStep2MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesSIPP$getPreviewIllustration$6(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16096getPreviewAdvantagesSippStep3TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesSIPP$getStoryIllustration$7(2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17126getStoryAdvantagesSippStep3MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesSIPP$getPreviewIllustration$6(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16097getPreviewAdvantagesSippStep4TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesSIPP$getStoryIllustration$7(3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17127getStoryAdvantagesSippStep4MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null), new StoryCardsSlider.StoryCardItem(getStoryAdvantagesSIPP$getPreviewIllustration$6(4), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16098getPreviewAdvantagesSippStep5TitleJxLJQgU(), new MfSParam[0]), getStoryAdvantagesSIPP$getStoryIllustration$7(4), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17128getStoryAdvantagesSippStep5MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null)}));
    }
}
