package com.moneyfarm.domain.stories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.StoryCardsSlider;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvantagesMFM.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/stories/AdvantagesMFM;", "", "<init>", "()V", "getStory", "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "getTrustPilotIndex", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AdvantagesMFM {
    public static final int $stable = 0;
    public static final AdvantagesMFM INSTANCE = new AdvantagesMFM();

    /* compiled from: AdvantagesMFM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AdvantagesMFM() {
    }

    private static final int getStory$getPreviewIllustration(PlatformEntity platformEntity, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[platformEntity.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (i == 0) {
                return R.drawable.ic_preview_advantages_mf_uk_1;
            }
            if (i == 1) {
                return R.drawable.ic_preview_advantages_mf_uk_2;
            }
            if (i == 2) {
                return R.drawable.ic_preview_advantages_mf_uk_3;
            }
            if (i == 3) {
                return R.drawable.ic_preview_advantages_mf_uk_4;
            }
            if (i == 4) {
                return R.drawable.ic_preview_advantages_mf_uk_5;
            }
            throw new IllegalArgumentException("Preview index " + i + " is not supported for MF Advantages " + platformEntity + " preview");
        }
        if (i == 0) {
            return R.drawable.ic_preview_advantages_mf_it_1;
        }
        if (i == 1) {
            return R.drawable.ic_preview_advantages_mf_it_2;
        }
        if (i == 2) {
            return R.drawable.ic_preview_advantages_mf_it_3;
        }
        if (i == 3) {
            return R.drawable.ic_preview_advantages_mf_it_4;
        }
        if (i == 4) {
            return R.drawable.ic_preview_advantages_mf_it_5;
        }
        if (i == 5) {
            return R.drawable.ic_preview_advantages_mf_it_6;
        }
        throw new IllegalArgumentException("Preview index " + i + " is not supported for MF Advantages " + platformEntity + " preview");
    }

    private static final int getStory$getStoryIllustration(PlatformEntity platformEntity, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[platformEntity.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (i == 0) {
                return R.drawable.ic_story_advantages_mf_uk_1;
            }
            if (i == 1) {
                return R.drawable.ic_story_advantages_mf_uk_2;
            }
            if (i == 2) {
                return R.drawable.ic_story_advantages_mf_uk_3;
            }
            if (i == 3) {
                return R.drawable.ic_story_advantages_mf_uk_4;
            }
            if (i == 4) {
                return R.drawable.ic_story_advantages_mf_uk_5;
            }
            throw new IllegalArgumentException("Story index " + i + " is not supported for MF Advantages " + platformEntity + " story");
        }
        if (i == 0) {
            return R.drawable.ic_story_advantages_mf_it_1;
        }
        if (i == 1) {
            return R.drawable.ic_story_advantages_mf_it_2;
        }
        if (i == 2) {
            return R.drawable.ic_story_advantages_mf_it_3;
        }
        if (i == 3) {
            return R.drawable.ic_story_advantages_mf_it_4;
        }
        if (i == 4) {
            return R.drawable.ic_story_advantages_mf_it_5;
        }
        if (i == 5) {
            return R.drawable.ic_story_advantages_mf_it_6;
        }
        throw new IllegalArgumentException("Story index " + i + " is not supported for MF Advantages " + platformEntity + " story");
    }

    public final List<StoryCardsSlider.StoryCardItem> getStory(PlatformEntity platform) {
        StoryCardsSlider.StoryCardItem storyCardItem;
        Intrinsics.checkNotNullParameter(platform, "platform");
        StoryCardsSlider.StoryCardItem[] storyCardItemArr = new StoryCardsSlider.StoryCardItem[6];
        storyCardItemArr[0] = new StoryCardsSlider.StoryCardItem(getStory$getPreviewIllustration(platform, 0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16084getPreviewAdvantagesMfStep1TitleJxLJQgU(), new MfSParam[0]), getStory$getStoryIllustration(platform, 0), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17114getStoryAdvantagesMfStep1MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        storyCardItemArr[1] = new StoryCardsSlider.StoryCardItem(getStory$getPreviewIllustration(platform, 1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16085getPreviewAdvantagesMfStep2TitleJxLJQgU(), new MfSParam[0]), getStory$getStoryIllustration(platform, 1), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17115getStoryAdvantagesMfStep2MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        storyCardItemArr[2] = new StoryCardsSlider.StoryCardItem(getStory$getPreviewIllustration(platform, 2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16086getPreviewAdvantagesMfStep3TitleJxLJQgU(), new MfSParam[0]), getStory$getStoryIllustration(platform, 2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17116getStoryAdvantagesMfStep3MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        storyCardItemArr[3] = new StoryCardsSlider.StoryCardItem(getStory$getPreviewIllustration(platform, 3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16087getPreviewAdvantagesMfStep4TitleJxLJQgU(), new MfSParam[0]), getStory$getStoryIllustration(platform, 3), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17117getStoryAdvantagesMfStep4MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        storyCardItemArr[4] = new StoryCardsSlider.StoryCardItem(getStory$getPreviewIllustration(platform, 4), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16088getPreviewAdvantagesMfStep5TitleJxLJQgU(), new MfSParam[0]), getStory$getStoryIllustration(platform, 4), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17118getStoryAdvantagesMfStep5MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i == 1) {
            storyCardItem = new StoryCardsSlider.StoryCardItem(getStory$getPreviewIllustration(platform, 5), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16089getPreviewAdvantagesMfStep6TitleJxLJQgU(), new MfSParam[0]), getStory$getStoryIllustration(platform, 5), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17119getStoryAdvantagesMfStep6MarkdownJxLJQgU(), new MfSParam[0]), null, 16, null);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            storyCardItem = null;
        }
        storyCardItemArr[5] = storyCardItem;
        return CollectionsKt.listOfNotNull((Object[]) storyCardItemArr);
    }

    public final int getTrustPilotIndex(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
