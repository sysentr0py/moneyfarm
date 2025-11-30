package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.databinding.ScreenPortfolioPreviewStoryBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.TrustPilotView;
import com.moneyfarm.ui.carousel.AbsStoryCarouselView;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewStories.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ&\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J&\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewStories;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/AbsPortfolioPreviewCollapsableSection;", "<init>", "()V", Session.JsonKeys.INIT, "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "mfmStory", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewStoryBinding;", "productTypeStory", "getFragmentActivity", "Lkotlin/Function0;", "Landroidx/fragment/app/FragmentActivity;", "initMfmStory", "story", "initProductTypeStory", "PortfolioPreviewStoriesTracker", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewStories extends AbsPortfolioPreviewCollapsableSection {
    public static final int $stable = 0;

    public final void init(VMPortfolioPreview component, ScreenPortfolioPreviewStoryBinding mfmStory, ScreenPortfolioPreviewStoryBinding productTypeStory, Function0<? extends FragmentActivity> getFragmentActivity) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(mfmStory, "mfmStory");
        Intrinsics.checkNotNullParameter(productTypeStory, "productTypeStory");
        Intrinsics.checkNotNullParameter(getFragmentActivity, "getFragmentActivity");
        initMfmStory(component, mfmStory, getFragmentActivity);
        initProductTypeStory(component, productTypeStory, getFragmentActivity);
    }

    private final void initMfmStory(final VMPortfolioPreview component, ScreenPortfolioPreviewStoryBinding story, final Function0<? extends FragmentActivity> getFragmentActivity) {
        boolean z;
        LinearLayout root = story.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        LinearLayout linearLayout = root;
        List<StoryCardsSlider.StoryCardItem> storyAdvantagesMFM = component.getStoryAdvantagesMFM();
        if (storyAdvantagesMFM != null) {
            List<StoryCardsSlider.StoryCardItem> mutableList = CollectionsKt.toMutableList((Collection) storyAdvantagesMFM);
            int storyAdvantagesMFMTrustPilotIndex = component.getStoryAdvantagesMFMTrustPilotIndex();
            StoryCardsSlider.StoryCardItem remove = mutableList.remove(storyAdvantagesMFMTrustPilotIndex);
            mutableList.add(storyAdvantagesMFMTrustPilotIndex, new StoryCardsSlider.StoryCardItem(remove.getMiniCardIllustration(), remove.getMiniCardTitle(), remove.getStoryIllustration(), remove.getStoryMarkdown(), new AbsStoryCarouselView.CustomView(new AbsStoryCarouselView.CustomView.C0331CustomView(new Function1() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewStories$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    View initMfmStory$lambda$7$lambda$6$lambda$3$lambda$2;
                    initMfmStory$lambda$7$lambda$6$lambda$3$lambda$2 = PortfolioPreviewStories.initMfmStory$lambda$7$lambda$6$lambda$3$lambda$2(VMPortfolioPreview.this, (Context) obj);
                    return initMfmStory$lambda$7$lambda$6$lambda$3$lambda$2;
                }
            }), null, 2, null)));
            story.storyHeader.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17776getWizardComponentPortfolioPreviewAdvantagesMfTitleJxLJQgU(), new MfSParam[0]));
            story.storySlider.setup(null, mutableList, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewStories$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    IStoryCarouselTracking initMfmStory$lambda$7$lambda$6$lambda$4;
                    initMfmStory$lambda$7$lambda$6$lambda$4 = PortfolioPreviewStories.initMfmStory$lambda$7$lambda$6$lambda$4(VMPortfolioPreview.this);
                    return initMfmStory$lambda$7$lambda$6$lambda$4;
                }
            }, null, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewStories$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    FragmentActivity initMfmStory$lambda$7$lambda$6$lambda$5;
                    initMfmStory$lambda$7$lambda$6$lambda$5 = PortfolioPreviewStories.initMfmStory$lambda$7$lambda$6$lambda$5(Function0.this);
                    return initMfmStory$lambda$7$lambda$6$lambda$5;
                }
            });
            z = true;
        } else {
            z = false;
        }
        linearLayout.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View initMfmStory$lambda$7$lambda$6$lambda$3$lambda$2(VMPortfolioPreview vMPortfolioPreview, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setGravity(1);
        LinearLayout linearLayout2 = linearLayout;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        linearLayout2.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        TrustPilotView trustPilotView = new TrustPilotView(context, null, 0, 6, null);
        trustPilotView.setup(vMPortfolioPreview.getDatamanager().getPlatformEntity());
        linearLayout.addView(trustPilotView);
        return linearLayout2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IStoryCarouselTracking initMfmStory$lambda$7$lambda$6$lambda$4(VMPortfolioPreview vMPortfolioPreview) {
        return new PortfolioPreviewStoriesTracker(PortfolioPreviewStoriesTracker.Type.Moneyfarm, vMPortfolioPreview);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentActivity initMfmStory$lambda$7$lambda$6$lambda$5(Function0 function0) {
        return (FragmentActivity) function0.invoke();
    }

    private final void initProductTypeStory(final VMPortfolioPreview component, ScreenPortfolioPreviewStoryBinding story, final Function0<? extends FragmentActivity> getFragmentActivity) {
        boolean z;
        LinearLayout root = story.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        LinearLayout linearLayout = root;
        Pair<String, List<StoryCardsSlider.StoryCardItem>> storyAdvantagesByProductType = component.getStoryAdvantagesByProductType();
        if (storyAdvantagesByProductType != null) {
            story.storyHeader.portfolioPreviewCollapsableHeader.setText(storyAdvantagesByProductType.getFirst());
            story.storySlider.setup(null, storyAdvantagesByProductType.getSecond(), new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewStories$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    IStoryCarouselTracking initProductTypeStory$lambda$10$lambda$8;
                    initProductTypeStory$lambda$10$lambda$8 = PortfolioPreviewStories.initProductTypeStory$lambda$10$lambda$8(VMPortfolioPreview.this);
                    return initProductTypeStory$lambda$10$lambda$8;
                }
            }, null, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewStories$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    FragmentActivity initProductTypeStory$lambda$10$lambda$9;
                    initProductTypeStory$lambda$10$lambda$9 = PortfolioPreviewStories.initProductTypeStory$lambda$10$lambda$9(Function0.this);
                    return initProductTypeStory$lambda$10$lambda$9;
                }
            });
            z = true;
        } else {
            z = false;
        }
        linearLayout.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IStoryCarouselTracking initProductTypeStory$lambda$10$lambda$8(VMPortfolioPreview vMPortfolioPreview) {
        return new PortfolioPreviewStoriesTracker(PortfolioPreviewStoriesTracker.Type.ProductType, vMPortfolioPreview);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentActivity initProductTypeStory$lambda$10$lambda$9(Function0 function0) {
        return (FragmentActivity) function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PortfolioPreviewStories.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000fH\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0013HÖ\u0001J\t\u0010\u001d\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewStories$PortfolioPreviewStoriesTracker;", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "type", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewStories$PortfolioPreviewStoriesTracker$Type;", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "<init>", "(Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewStories$PortfolioPreviewStoriesTracker$Type;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;)V", "getType", "()Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewStories$PortfolioPreviewStoriesTracker$Type;", "getComponent", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "onTrackingStoryForward", "", "storyId", "", "onTrackingStoryBackward", "onTrackingStoryChange", AnalyticsPropertyKeys.STEP, "", "onTrackingCtaPress", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PortfolioPreviewStoriesTracker implements IStoryCarouselTracking {
        private final VMPortfolioPreview component;
        private final Type type;

        /* compiled from: PortfolioPreviewStories.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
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
                int[] iArr2 = new int[Type.values().length];
                try {
                    iArr2[Type.Moneyfarm.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[Type.ProductType.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public static /* synthetic */ PortfolioPreviewStoriesTracker copy$default(PortfolioPreviewStoriesTracker portfolioPreviewStoriesTracker, Type type, VMPortfolioPreview vMPortfolioPreview, int i, Object obj) {
            if ((i & 1) != 0) {
                type = portfolioPreviewStoriesTracker.type;
            }
            if ((i & 2) != 0) {
                vMPortfolioPreview = portfolioPreviewStoriesTracker.component;
            }
            return portfolioPreviewStoriesTracker.copy(type, vMPortfolioPreview);
        }

        /* renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final VMPortfolioPreview getComponent() {
            return this.component;
        }

        public final PortfolioPreviewStoriesTracker copy(Type type, VMPortfolioPreview component) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(component, "component");
            return new PortfolioPreviewStoriesTracker(type, component);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioPreviewStoriesTracker)) {
                return false;
            }
            PortfolioPreviewStoriesTracker portfolioPreviewStoriesTracker = (PortfolioPreviewStoriesTracker) other;
            return this.type == portfolioPreviewStoriesTracker.type && Intrinsics.areEqual(this.component, portfolioPreviewStoriesTracker.component);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.component.hashCode();
        }

        @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
        public void onTrackingCtaPress(String storyId, String type) {
            Intrinsics.checkNotNullParameter(storyId, "storyId");
            Intrinsics.checkNotNullParameter(type, "type");
        }

        @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
        public void onTrackingStoryBackward(String storyId) {
            Intrinsics.checkNotNullParameter(storyId, "storyId");
        }

        @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
        public void onTrackingStoryForward(String storyId) {
            Intrinsics.checkNotNullParameter(storyId, "storyId");
        }

        public String toString() {
            return "PortfolioPreviewStoriesTracker(type=" + this.type + ", component=" + this.component + ")";
        }

        public PortfolioPreviewStoriesTracker(Type type, VMPortfolioPreview component) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(component, "component");
            this.type = type;
            this.component = component;
        }

        public final VMPortfolioPreview getComponent() {
            return this.component;
        }

        public final Type getType() {
            return this.type;
        }

        @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
        public void onStoryStepChange(String str, int i, int i2) {
            super.onStoryStepChange(str, i, i2);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: PortfolioPreviewStories.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewStories$PortfolioPreviewStoriesTracker$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Moneyfarm", "ProductType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type Moneyfarm = new Type("Moneyfarm", 0);
            public static final Type ProductType = new Type("ProductType", 1);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{Moneyfarm, ProductType};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Type(String str, int i) {
            }
        }

        @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
        public void onTrackingStoryChange(String storyId, int step) {
            TrackableEvent.WizardEventStoryViewed.Story story;
            Intrinsics.checkNotNullParameter(storyId, "storyId");
            int i = WhenMappings.$EnumSwitchMapping$1[this.type.ordinal()];
            if (i == 1) {
                story = TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyMoneyfarm;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                PortfolioType portfolioType = this.component.getPortfolioType();
                int i2 = portfolioType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[portfolioType.ordinal()];
                if (i2 == 1) {
                    story = TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyGIA;
                } else if (i2 == 2) {
                    story = TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyISA;
                } else if (i2 == 3) {
                    story = TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyJISA;
                } else if (i2 == 4) {
                    story = TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyPIP;
                } else {
                    story = i2 != 5 ? null : TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhySIPP;
                }
            }
            if (story != null) {
                this.component.getManager().track(new TrackableEvent.WizardEventStoryViewed(story, step));
            }
        }
    }
}
