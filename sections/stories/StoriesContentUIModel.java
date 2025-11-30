package com.moneyfarm.sections.stories;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.R;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.dialogs.BottomSheetFullscreenDialog;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance;
import com.moneyfarm.sections.stories.IStoriesContentTracking;
import com.moneyfarm.sections.stories.StoriesContentType;
import com.moneyfarm.sections.stories.StoriesContentUIModel;
import com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.compose.EsgFooterKt;
import com.moneyfarm.ui.models.ImageModel;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoriesContentUIModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0004\u0016\u0017\u0018\u0019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", "", "storyId", "", "pages", "", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Page;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStoryId", "()Ljava/lang/String;", "getPages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Companion", "Hint", "Page", "CTA", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class StoriesContentUIModel {
    private final List<Page> pages;
    private final String storyId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoriesContentUIModel copy$default(StoriesContentUIModel storiesContentUIModel, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storiesContentUIModel.storyId;
        }
        if ((i & 2) != 0) {
            list = storiesContentUIModel.pages;
        }
        return storiesContentUIModel.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStoryId() {
        return this.storyId;
    }

    public final List<Page> component2() {
        return this.pages;
    }

    public final StoriesContentUIModel copy(String storyId, List<Page> pages) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        Intrinsics.checkNotNullParameter(pages, "pages");
        return new StoriesContentUIModel(storyId, pages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesContentUIModel)) {
            return false;
        }
        StoriesContentUIModel storiesContentUIModel = (StoriesContentUIModel) other;
        return Intrinsics.areEqual(this.storyId, storiesContentUIModel.storyId) && Intrinsics.areEqual(this.pages, storiesContentUIModel.pages);
    }

    public int hashCode() {
        return (this.storyId.hashCode() * 31) + this.pages.hashCode();
    }

    public String toString() {
        return "StoriesContentUIModel(storyId=" + this.storyId + ", pages=" + this.pages + ")";
    }

    public StoriesContentUIModel(String storyId, List<Page> pages) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        Intrinsics.checkNotNullParameter(pages, "pages");
        this.storyId = storyId;
        this.pages = pages;
    }

    public final List<Page> getPages() {
        return this.pages;
    }

    public final String getStoryId() {
        return this.storyId;
    }

    /* compiled from: StoriesContentUIModel.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000b¢\u0006\u0004\b\u0013\u0010\u0014JR\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bJJ\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bJJ\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bJR\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u001b2:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bJR\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u001d2:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bJJ\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bJR\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020 2:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bJR\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\"2:\u0010\n\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000b¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Companion;", "", "<init>", "()V", "adviceAndExecution", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", "context", "Landroid/content/Context;", "data", "Lcom/moneyfarm/sections/stories/StoriesContentType$AdviceAndExecution;", "onCtaClick", "Lkotlin/Function2;", "Lcom/moneyfarm/router/AppRoute;", "Lkotlin/ParameterName;", "name", "route", "Lcom/moneyfarm/sections/stories/IStoriesContentTracking$CTA;", "trackCta", "", "adviceAndExecution-8KfIkq4", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", InvestmentStyleKt.ESG_KEY, Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "isaCash", InvestmentTypeKt.JISA_KEY, "lifeInsurance", "Lcom/moneyfarm/sections/stories/StoriesContentType$LifeInsurance;", "liquidityPlus", "Lcom/moneyfarm/sections/stories/StoriesContentType$LiquidityPlus;", "recurringInvestment", "shareInvesting", "Lcom/moneyfarm/sections/stories/StoriesContentType$ShareInvesting;", "thematics", "Lcom/moneyfarm/sections/stories/StoriesContentType$Thematics;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {

        /* compiled from: StoriesContentUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[PlatformEntity.values().length];
                try {
                    iArr[PlatformEntity.GB.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformEntity.IT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[StoriesContentType.ShareInvesting.Target.values().length];
                try {
                    iArr2[StoriesContentType.ShareInvesting.Target.GiaIntro.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[StoriesContentType.ShareInvesting.Target.IsaIntro.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[StoriesContentType.ShareInvesting.Target.ShareInvestingIntroUk.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[StoriesContentType.ShareInvesting.Target.ShareInvestingIntroIt.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* renamed from: adviceAndExecution-8KfIkq4, reason: not valid java name */
        public final StoriesContentUIModel m20905adviceAndExecution8KfIkq4(Context context, final String data, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            CTA cta;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            Page[] pageArr = new Page[3];
            pageArr[0] = new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17134getStoryAdviceExecutionGoldmanStep1MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17133getStoryAdviceExecutionGoldmanStep1ImagePathJxLJQgU())), null, 44, null);
            pageArr[1] = new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17135getStoryAdviceExecutionGoldmanStep2MarkdownJxLJQgU(), new MfSParam[0]), null, null, null, null, 60, null);
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17136getStoryAdviceExecutionGoldmanStep3MarkdownJxLJQgU(), new MfSParam[0]);
            CTA[] ctaArr = new CTA[2];
            ctaArr[0] = new CTA(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17132getStoryAdviceExecutionGoldmanDiscoverCtaJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit adviceAndExecution_8KfIkq4$lambda$4$lambda$0;
                    adviceAndExecution_8KfIkq4$lambda$4$lambda$0 = StoriesContentUIModel.Companion.adviceAndExecution_8KfIkq4$lambda$4$lambda$0(Function2.this);
                    return adviceAndExecution_8KfIkq4$lambda$4$lambda$0;
                }
            });
            if (data != null) {
                cta = new CTA(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17130getStoryAdviceExecutionGoldmanContinueApplicationCtaJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit adviceAndExecution_8KfIkq4$lambda$4$lambda$2$lambda$1;
                        adviceAndExecution_8KfIkq4$lambda$4$lambda$2$lambda$1 = StoriesContentUIModel.Companion.adviceAndExecution_8KfIkq4$lambda$4$lambda$2$lambda$1(Function2.this, data);
                        return adviceAndExecution_8KfIkq4$lambda$4$lambda$2$lambda$1;
                    }
                });
            } else {
                cta = new CTA(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17131getStoryAdviceExecutionGoldmanCreatePortfolioCtaJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit adviceAndExecution_8KfIkq4$lambda$4$lambda$3;
                        adviceAndExecution_8KfIkq4$lambda$4$lambda$3 = StoriesContentUIModel.Companion.adviceAndExecution_8KfIkq4$lambda$4$lambda$3(Function2.this);
                        return adviceAndExecution_8KfIkq4$lambda$4$lambda$3;
                    }
                });
            }
            ctaArr[1] = cta;
            pageArr[2] = new Page("page-3", m12700smithersCeaDx_A, null, null, null, CollectionsKt.listOf((Object[]) ctaArr), 28, null);
            return new StoriesContentUIModel("share-investing-advice", CollectionsKt.listOf((Object[]) pageArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit adviceAndExecution_8KfIkq4$lambda$4$lambda$0(Function2 function2) {
            function2.invoke(new AppRoute.RouteToDiscoverGSProduct(null), null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit adviceAndExecution_8KfIkq4$lambda$4$lambda$2$lambda$1(Function2 function2, String str) {
            function2.invoke(new AppRoute.RouteToOnBoardingCallback("?applicationId=" + str), IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit adviceAndExecution_8KfIkq4$lambda$4$lambda$3(Function2 function2) {
            function2.invoke(new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_ADVICE_AND_EXECUTION, null, null, null, 14, null), IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final StoriesContentUIModel esg(Context context, final Fragment fragment, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            int i = 40;
            DefaultConstructorMarker defaultConstructorMarker = null;
            Function2 function2 = null;
            List list = null;
            return new StoriesContentUIModel(InvestmentStyleKt.ESG_KEY, CollectionsKt.listOf((Object[]) new Page[]{new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17141getStoryEsgStep1MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17139getStoryEsgStep1FooterJxLJQgU(), new MfSParam[0]), function2, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17140getStoryEsgStep1ImagePathJxLJQgU())), list, i, defaultConstructorMarker), new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17146getStoryEsgStep2MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17142getStoryEsgStep2FooterJxLJQgU(), new MfSParam[0]), ComposableLambdaKt.composableLambdaInstance(-405364620, true, new Function2() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit esg$lambda$14$lambda$10;
                    esg$lambda$14$lambda$10 = StoriesContentUIModel.Companion.esg$lambda$14$lambda$10(Fragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return esg$lambda$14$lambda$10;
                }
            }), null, null, 48, null), new Page("page-3", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17151getStoryEsgStep3MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17147getStoryEsgStep3FooterJxLJQgU(), new MfSParam[0]), ComposableSingletons$StoriesContentUIModelKt.INSTANCE.getLambda$691953269$app_playStoreRelease(), 0 == true ? 1 : 0, null, 48, null), new Page("page-4", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17154getStoryEsgStep4MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17152getStoryEsgStep4FooterJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17153getStoryEsgStep4ImagePathJxLJQgU())), null, 40, null), new Page("page-5", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17157getStoryEsgStep5MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17155getStoryEsgStep5FooterJxLJQgU(), new MfSParam[0]), null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17156getStoryEsgStep5ImagePathJxLJQgU())), null, 40, null), new Page("page-6", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17162getStoryEsgStep6MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17158getStoryEsgStep6FooterJxLJQgU(), new MfSParam[0]), ComposableLambdaKt.composableLambdaInstance(-311060360, true, new Function2() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit esg$lambda$14$lambda$12;
                    esg$lambda$14$lambda$12 = StoriesContentUIModel.Companion.esg$lambda$14$lambda$12(Fragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return esg$lambda$14$lambda$12;
                }
            }), 0 == true ? 1 : 0, null, 48, null), new Page("page-7", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17165getStoryEsgStep7MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17163getStoryEsgStep7FooterJxLJQgU(), new MfSParam[0]), function2, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17164getStoryEsgStep7ImagePathJxLJQgU())), list, i, defaultConstructorMarker), new Page("page-8", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17170getStoryEsgStep8MarkdownJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17166getStoryEsgStep8FooterJxLJQgU(), new MfSParam[0]), ComposableSingletons$StoriesContentUIModelKt.INSTANCE.getLambda$1883575418$app_playStoreRelease(), null, CollectionsKt.listOf(new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17138getStoryEsgCtaJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit esg$lambda$14$lambda$13;
                    esg$lambda$14$lambda$13 = StoriesContentUIModel.Companion.esg$lambda$14$lambda$13(Function2.this);
                    return esg$lambda$14$lambda$13;
                }
            })), 16, null)}));
        }

        private static final void esg$lambda$14$getFooter(final Fragment fragment, Composer composer, int i) {
            ComposerKt.sourceInformationMarkerStart(composer, 2103564051, "C(getFooter)81@4068L882,80@4011L1032:StoriesContentUIModel.kt#xgrwfc");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2103564051, i, -1, "com.moneyfarm.sections.stories.StoriesContentUIModel.Companion.esg.<anonymous>.getFooter (StoriesContentUIModel.kt:80)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1404539355, "CC(remember):StoriesContentUIModel.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit esg$lambda$14$getFooter$lambda$8$lambda$7;
                        esg$lambda$14$getFooter$lambda$8$lambda$7 = StoriesContentUIModel.Companion.esg$lambda$14$getFooter$lambda$8$lambda$7(Fragment.this);
                        return esg$lambda$14$getFooter$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EsgFooterKt.EsgFooter(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15639getPortfolioEsgRatingFooterJxLJQgU(), new MfSParam[0]), ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit esg$lambda$14$getFooter$lambda$8$lambda$7(Fragment fragment) {
            Context requireContext = fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(requireContext), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15638getPortfolioEsgRatingDisclaimerTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15637getPortfolioEsgRatingDisclaimerTextJxLJQgU(), new MfSParam[0]));
            final BottomSheetFullscreenDialog customView$default = BottomSheetFullscreenDialog.setCustomView$default(new BottomSheetFullscreenDialog(), text, false, 2, null);
            customView$default.setSkipCollapsed(true);
            text.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, Integer.valueOf(R.dimen.CommonMargin16), new View.OnClickListener() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetFullscreenDialog.this.dismiss();
                }
            });
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            customView$default.show(childFragmentManager, fragment.getView());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit esg$lambda$14$lambda$10(final Fragment fragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C116@6062L6,120@6436L15,113@5833L648:StoriesContentUIModel.kt#xgrwfc");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-405364620, i, -1, "com.moneyfarm.sections.stories.StoriesContentUIModel.Companion.esg.<anonymous>.<anonymous> (StoriesContentUIModel.kt:113)");
                }
                StoryScoreBoxKt.m20915StoryScoreBoxoC9nPe0(HugeIcons.INSTANCE.getIcon("cloud-download"), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getFeature().getEsg().m12497getRegular0d7_KjU(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17144getStoryEsgStep2InfoBoxTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17145getStoryEsgStep2InfoBoxTitleScoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17143getStoryEsgStep2InfoBoxDescriptionJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), ComposableLambdaKt.rememberComposableLambda(156090417, true, new Function2() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit esg$lambda$14$lambda$10$lambda$9;
                        esg$lambda$14$lambda$10$lambda$9 = StoriesContentUIModel.Companion.esg$lambda$14$lambda$10$lambda$9(Fragment.this, (Composer) obj, ((Integer) obj2).intValue());
                        return esg$lambda$14$lambda$10$lambda$9;
                    }
                }, composer, 54), composer, 1572864 | HugeIcons.$stable, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit esg$lambda$14$lambda$10$lambda$9(Fragment fragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C120@6438L11:StoriesContentUIModel.kt#xgrwfc");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(156090417, i, -1, "com.moneyfarm.sections.stories.StoriesContentUIModel.Companion.esg.<anonymous>.<anonymous>.<anonymous> (StoriesContentUIModel.kt:120)");
                }
                esg$lambda$14$getFooter(fragment, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit esg$lambda$14$lambda$12(final Fragment fragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C168@9218L6,172@9592L15,165@8996L641:StoriesContentUIModel.kt#xgrwfc");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-311060360, i, -1, "com.moneyfarm.sections.stories.StoriesContentUIModel.Companion.esg.<anonymous>.<anonymous> (StoriesContentUIModel.kt:165)");
                }
                StoryScoreBoxKt.m20915StoryScoreBoxoC9nPe0(HugeIcons.INSTANCE.getIcon("leaf-03"), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getFeature().getEsg().m12497getRegular0d7_KjU(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17160getStoryEsgStep6InfoBoxTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17161getStoryEsgStep6InfoBoxTitleScoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17159getStoryEsgStep6InfoBoxDescriptionJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), ComposableLambdaKt.rememberComposableLambda(250394677, true, new Function2() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit esg$lambda$14$lambda$12$lambda$11;
                        esg$lambda$14$lambda$12$lambda$11 = StoriesContentUIModel.Companion.esg$lambda$14$lambda$12$lambda$11(Fragment.this, (Composer) obj, ((Integer) obj2).intValue());
                        return esg$lambda$14$lambda$12$lambda$11;
                    }
                }, composer, 54), composer, 1572864 | HugeIcons.$stable, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit esg$lambda$14$lambda$12$lambda$11(Fragment fragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C172@9594L11:StoriesContentUIModel.kt#xgrwfc");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(250394677, i, -1, "com.moneyfarm.sections.stories.StoriesContentUIModel.Companion.esg.<anonymous>.<anonymous>.<anonymous> (StoriesContentUIModel.kt:172)");
                }
                esg$lambda$14$getFooter(fragment, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit esg$lambda$14$lambda$13(Function2 function2) {
            function2.invoke(null, IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        public final StoriesContentUIModel isaCash(Context context, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            int i = 44;
            DefaultConstructorMarker defaultConstructorMarker = null;
            Function2 function2 = null;
            List list = null;
            int i2 = 44;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            String str = null;
            Function2 function22 = null;
            List list2 = null;
            return new StoriesContentUIModel("isa-cash", CollectionsKt.listOf((Object[]) new Page[]{new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17177getStoryIsaCashStep1MarkdownJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]))), null, function2, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17176getStoryIsaCashStep1ImagePathJxLJQgU())), list, i, defaultConstructorMarker), new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17179getStoryIsaCashStep2MarkdownJxLJQgU(), new MfSParam[0]), str, function22, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17178getStoryIsaCashStep2ImagePathJxLJQgU())), list2, i2, defaultConstructorMarker2), new Page("page-3", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17181getStoryIsaCashStep3MarkdownJxLJQgU(), new MfSParam[0]), null, function2, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17180getStoryIsaCashStep3ImagePathJxLJQgU())), list, i, defaultConstructorMarker), new Page("page-4", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17183getStoryIsaCashStep4MarkdownJxLJQgU(), new MfSParam[0]), str, function22, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17182getStoryIsaCashStep4ImagePathJxLJQgU())), list2, i2, defaultConstructorMarker2), new Page("page-5", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17185getStoryIsaCashStep5MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17184getStoryIsaCashStep5ImagePathJxLJQgU())), CollectionsKt.listOf(new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17175getStoryIsaCashCtaJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit isaCash$lambda$15;
                    isaCash$lambda$15 = StoriesContentUIModel.Companion.isaCash$lambda$15(Function2.this);
                    return isaCash$lambda$15;
                }
            })), 12, null)}));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit isaCash$lambda$15(Function2 function2) {
            function2.invoke(new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_CASH, null, null, null, 14, null), IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final StoriesContentUIModel jisa(Context context, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            return new StoriesContentUIModel(InvestmentTypeKt.JISA_KEY, CollectionsKt.listOf((Object[]) new Page[]{new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17191getStoryJisaStep1MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17190getStoryJisaStep1ImagePathJxLJQgU())), null, 44, null), new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17193getStoryJisaStep2MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17192getStoryJisaStep2ImagePathJxLJQgU())), null, 44, null), new Page("page-3", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17195getStoryJisaStep3MarkdownJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17194getStoryJisaStep3ImagePathJxLJQgU())), null, 44, null), new Page("page-4", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17197getStoryJisaStep4MarkdownJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17196getStoryJisaStep4ImagePathJxLJQgU())), null, 44, null), new Page("page-5", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17201getStoryJisaStep5MarkdownJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, ComposableSingletons$StoriesContentUIModelKt.INSTANCE.getLambda$1386824862$app_playStoreRelease(), 0 == true ? 1 : 0, null, 52, null), new Page("page-6", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17203getStoryJisaStep6MarkdownJxLJQgU(), new MfSParam[0]), null, 0 == true ? 1 : 0, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17202getStoryJisaStep6ImagePathJxLJQgU())), CollectionsKt.listOf(new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13908getGenericCtaLearnMoreJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit jisa$lambda$16;
                    jisa$lambda$16 = StoriesContentUIModel.Companion.jisa$lambda$16(Function2.this);
                    return jisa$lambda$16;
                }
            })), 12, null)}));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit jisa$lambda$16(Function2 function2) {
            function2.invoke(new AppRoute.RouteToNewProductIntroPage(ProductIntroType.JISA, null, null, null, 14, null), IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final StoriesContentUIModel lifeInsurance(Context context, StoriesContentType.LifeInsurance data, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            Page[] pageArr = new Page[6];
            pageArr[0] = new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17207getStoryLifeInsuranceStep1MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17206getStoryLifeInsuranceStep1ImagePathJxLJQgU())), null, 44, null);
            pageArr[1] = new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17209getStoryLifeInsuranceStep2MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17208getStoryLifeInsuranceStep2ImagePathJxLJQgU())), null, 44, null);
            Object[] objArr = 0 == true ? 1 : 0;
            pageArr[2] = new Page("page-3", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17211getStoryLifeInsuranceStep3MarkdownJxLJQgU(), new MfSParam[0]), objArr, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17210getStoryLifeInsuranceStep3ImagePathJxLJQgU())), null, 44, null);
            Object[] objArr2 = 0 == true ? 1 : 0;
            Object[] objArr3 = 0 == true ? 1 : 0;
            pageArr[3] = new Page("page-4", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17212getStoryLifeInsuranceStep4MarkdownJxLJQgU(), new MfSParam[0]), objArr2, null, objArr3, null, 60, null);
            Object[] objArr4 = 0 == true ? 1 : 0;
            Object[] objArr5 = 0 == true ? 1 : 0;
            Object[] objArr6 = 0 == true ? 1 : 0;
            pageArr[4] = new Page("page-5", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17213getStoryLifeInsuranceStep5MarkdownJxLJQgU(), new MfSParam[0]), objArr5, objArr4, objArr6, null, 60, null);
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17215getStoryLifeInsuranceStep6MarkdownJxLJQgU(), new MfSParam[0]);
            ImageModel.Remote m21356boximpl = ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17214getStoryLifeInsuranceStep6ImagePathJxLJQgU()));
            List createListBuilder = CollectionsKt.createListBuilder();
            if (data.getProductIntroEnabled()) {
                createListBuilder.add(new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17205getStoryLifeInsuranceCtaJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit lifeInsurance$lambda$19$lambda$18$lambda$17;
                        lifeInsurance$lambda$19$lambda$18$lambda$17 = StoriesContentUIModel.Companion.lifeInsurance$lambda$19$lambda$18$lambda$17(Function2.this);
                        return lifeInsurance$lambda$19$lambda$18$lambda$17;
                    }
                }));
            }
            Unit unit = Unit.INSTANCE;
            pageArr[5] = new Page("page-6", m12700smithersCeaDx_A, null, null, m21356boximpl, CollectionsKt.build(createListBuilder), 12, null);
            return new StoriesContentUIModel(ProductIntroLifeInsurance.STORY_ID, CollectionsKt.listOf((Object[]) pageArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit lifeInsurance$lambda$19$lambda$18$lambda$17(Function2 function2) {
            function2.invoke(new AppRoute.RouteToNewProductIntroPage(ProductIntroType.LIFE_INSURANCE, null, null, null, 14, null), IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final StoriesContentUIModel liquidityPlus(Context context, final StoriesContentType.LiquidityPlus data, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            String m17227getStoryLiquidityPlusStep5DisinvestmentMarkdownJxLJQgU;
            String m17218getStoryLiquidityPlusDisinvestmentCtaJxLJQgU;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            Page[] pageArr = new Page[5];
            pageArr[0] = new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17220getStoryLiquidityPlusStep1MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17219getStoryLiquidityPlusStep1ImagePathJxLJQgU())), null, 44, null);
            pageArr[1] = new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17222getStoryLiquidityPlusStep2MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17221getStoryLiquidityPlusStep2ImagePathJxLJQgU())), null, 44, null);
            Object[] objArr = 0 == true ? 1 : 0;
            pageArr[2] = new Page("page-3", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17224getStoryLiquidityPlusStep3MarkdownJxLJQgU(), new MfSParam[0]), objArr, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17223getStoryLiquidityPlusStep3ImagePathJxLJQgU())), null, 44, null);
            Object[] objArr2 = 0 == true ? 1 : 0;
            pageArr[3] = new Page("page-4", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17226getStoryLiquidityPlusStep4MarkdownJxLJQgU(), new MfSParam[0]), objArr2, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17225getStoryLiquidityPlusStep4ImagePathJxLJQgU())), null, 44, null);
            MfS.Companion companion = MfS.INSTANCE;
            if (data.getPortfolioId() == null) {
                m17227getStoryLiquidityPlusStep5DisinvestmentMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m17229getStoryLiquidityPlusStep5MarkdownJxLJQgU();
            } else {
                m17227getStoryLiquidityPlusStep5DisinvestmentMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m17227getStoryLiquidityPlusStep5DisinvestmentMarkdownJxLJQgU();
            }
            String m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m17227getStoryLiquidityPlusStep5DisinvestmentMarkdownJxLJQgU, new MfSParam[0]);
            ImageModel.Remote m21356boximpl = ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17228getStoryLiquidityPlusStep5ImagePathJxLJQgU()));
            MfS.Companion companion2 = MfS.INSTANCE;
            if (data.getPortfolioId() == null) {
                m17218getStoryLiquidityPlusDisinvestmentCtaJxLJQgU = MfSSmithersKey.INSTANCE.m17217getStoryLiquidityPlusCtaJxLJQgU();
            } else {
                m17218getStoryLiquidityPlusDisinvestmentCtaJxLJQgU = MfSSmithersKey.INSTANCE.m17218getStoryLiquidityPlusDisinvestmentCtaJxLJQgU();
            }
            pageArr[4] = new Page("page-5", m12700smithersCeaDx_A, null, null, m21356boximpl, CollectionsKt.listOf(new CTA(companion2.m12700smithersCeaDx_A(m17218getStoryLiquidityPlusDisinvestmentCtaJxLJQgU, new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit liquidityPlus$lambda$22$lambda$21;
                    liquidityPlus$lambda$22$lambda$21 = StoriesContentUIModel.Companion.liquidityPlus$lambda$22$lambda$21(Function2.this, data);
                    return liquidityPlus$lambda$22$lambda$21;
                }
            })), 12, null);
            return new StoriesContentUIModel("liquidity-plus", CollectionsKt.listOf((Object[]) pageArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit liquidityPlus$lambda$22$lambda$21(Function2 function2, StoriesContentType.LiquidityPlus liquidityPlus) {
            AppRoute.RouteTo routeToProductList;
            String portfolioId = liquidityPlus.getPortfolioId();
            if (portfolioId != null) {
                routeToProductList = new AppRoute.RouteToRecommendationReview(portfolioId);
            } else {
                int i = WhenMappings.$EnumSwitchMapping$0[liquidityPlus.getPlatform().ordinal()];
                if (i == 1) {
                    routeToProductList = new AppRoute.RouteToProductList(AppRoute.RouteToProductList.Variant.ManagedPortfolios);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    routeToProductList = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA, null, null, null, 14, null);
                }
            }
            function2.invoke(routeToProductList, IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final StoriesContentUIModel recurringInvestment(Context context, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new StoriesContentUIModel("recurringInvestment", CollectionsKt.listOf((Object[]) new Page[]{new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17233getStoryRecurringInvestmentStep1MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17232getStoryRecurringInvestmentStep1ImagePathJxLJQgU())), null, 44, defaultConstructorMarker), new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17234getStoryRecurringInvestmentStep2MarkdownJxLJQgU(), new MfSParam[0]), null, null, null, null, 60, null), new Page("page-3", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17236getStoryRecurringInvestmentStep3MarkdownJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, 0 == true ? 1 : 0, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17235getStoryRecurringInvestmentStep3ImagePathJxLJQgU())), null, 44, null), new Page("page-4", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17238getStoryRecurringInvestmentStep4MarkdownJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17237getStoryRecurringInvestmentStep4ImagePathJxLJQgU())), null, 44, null), new Page("page-5", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17240getStoryRecurringInvestmentStep5MarkdownJxLJQgU(), new MfSParam[0]), 0 == true ? 1 : 0, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17239getStoryRecurringInvestmentStep5ImagePathJxLJQgU())), null, 44, null), new Page("page-6", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17241getStoryRecurringInvestmentStep6MarkdownJxLJQgU(), new MfSParam[0]), null, null, null, CollectionsKt.listOf(new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17231getStoryRecurringInvestmentCtaJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit recurringInvestment$lambda$23;
                    recurringInvestment$lambda$23 = StoriesContentUIModel.Companion.recurringInvestment$lambda$23(Function2.this);
                    return recurringInvestment$lambda$23;
                }
            })), 28, defaultConstructorMarker)}));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit recurringInvestment$lambda$23(Function2 function2) {
            function2.invoke(new AppRoute.RouteToAddMoneyCallback("?source=available-cash&frequency=monthly"), IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        public final StoriesContentUIModel shareInvesting(Context context, StoriesContentType.ShareInvesting data, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            final Pair pair;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            Page[] pageArr = new Page[3];
            pageArr[0] = new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17247getStoryShareInvestingStep1MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17246getStoryShareInvestingStep1ImagePathJxLJQgU())), null, 44, null);
            pageArr[1] = new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17249getStoryShareInvestingStep2MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17248getStoryShareInvestingStep2ImagePathJxLJQgU())), null, 44, null);
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17250getStoryShareInvestingStep3MarkdownJxLJQgU(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$1[data.getTarget().ordinal()];
            if (i == 1) {
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17244getStoryShareInvestingDiscoverGiaCtaJxLJQgU()), new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_XO, null, null, null, 14, null));
            } else if (i == 2) {
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17245getStoryShareInvestingDiscoverIsaCtaJxLJQgU()), new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_XO, null, null, null, 14, null));
            } else if (i == 3) {
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17243getStoryShareInvestingCreatePortfolioCtaJxLJQgU()), new AppRoute.RouteToProductList(AppRoute.RouteToProductList.Variant.ShareInvesting));
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17243getStoryShareInvestingCreatePortfolioCtaJxLJQgU()), new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_XO, null, null, null, 14, null));
            }
            MfS.Companion companion = MfS.INSTANCE;
            MfSSmithersKey mfSSmithersKey = (MfSSmithersKey) pair.getFirst();
            pageArr[2] = new Page("page-3", m12700smithersCeaDx_A, null, null, null, CollectionsKt.listOf(new CTA(companion.m12700smithersCeaDx_A(mfSSmithersKey != null ? mfSSmithersKey.m12710unboximpl() : null, new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit shareInvesting$lambda$26$lambda$25$lambda$24;
                    shareInvesting$lambda$26$lambda$25$lambda$24 = StoriesContentUIModel.Companion.shareInvesting$lambda$26$lambda$25$lambda$24(Function2.this, pair);
                    return shareInvesting$lambda$26$lambda$25$lambda$24;
                }
            })), 28, null);
            return new StoriesContentUIModel(AppRoute.ModalRouteContactUs.CALL_REASON_XO, CollectionsKt.listOf((Object[]) pageArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit shareInvesting$lambda$26$lambda$25$lambda$24(Function2 function2, Pair pair) {
            function2.invoke(pair.getSecond(), IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final StoriesContentUIModel thematics(Context context, final StoriesContentType.Thematics data, final Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> onCtaClick) {
            String m13898getGenericCtaCloseJxLJQgU;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
            Page[] pageArr = new Page[6];
            pageArr[0] = new Page("page-1", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17254getStoryThematicInvestingStep1MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17253getStoryThematicInvestingStep1ImagePathJxLJQgU())), null, 44, null);
            pageArr[1] = new Page("page-2", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17256getStoryThematicInvestingStep2MarkdownJxLJQgU(), new MfSParam[0]), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17255getStoryThematicInvestingStep2ImagePathJxLJQgU())), null, 44, null);
            pageArr[2] = new Page("page-3", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17258getStoryThematicInvestingStep3MarkdownJxLJQgU(), new MfSParam[0]), null == true ? 1 : 0, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17257getStoryThematicInvestingStep3ImagePathJxLJQgU())), null, 44, null);
            String str = "page-4";
            pageArr[3] = new Page(str, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17260getStoryThematicInvestingStep4MarkdownJxLJQgU(), new MfSParam(MfSParam.Key.Threshold.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, data.getThresholdMin(), false, null, 4, null)), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, data.getThresholdMin().divide(isNotAttached.bigDecimal((Number) 5)), false, null, 4, null))), null, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17259getStoryThematicInvestingStep4ImagePathJxLJQgU())), null, 44, null);
            pageArr[4] = new Page("page-5", MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17262getStoryThematicInvestingStep5MarkdownJxLJQgU(), new MfSParam[0]), null == true ? 1 : 0, null, ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17261getStoryThematicInvestingStep5ImagePathJxLJQgU())), null, 44, null);
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17264getStoryThematicInvestingStep6MarkdownJxLJQgU(), new MfSParam[0]);
            ImageModel.Remote m21356boximpl = ImageModel.Remote.m21356boximpl(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m17263getStoryThematicInvestingStep6ImagePathJxLJQgU()));
            MfS.Companion companion = MfS.INSTANCE;
            if (data.getThematicJourneyEnabled()) {
                m13898getGenericCtaCloseJxLJQgU = MfSSmithersKey.INSTANCE.m17252getStoryThematicInvestingCtaExploreJxLJQgU();
            } else {
                m13898getGenericCtaCloseJxLJQgU = MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU();
            }
            pageArr[5] = new Page("page-6", m12700smithersCeaDx_A, null, null, m21356boximpl, CollectionsKt.listOf(new CTA(companion.m12700smithersCeaDx_A(m13898getGenericCtaCloseJxLJQgU, new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.stories.StoriesContentUIModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit thematics$lambda$28$lambda$27;
                    thematics$lambda$28$lambda$27 = StoriesContentUIModel.Companion.thematics$lambda$28$lambda$27(Function2.this, data);
                    return thematics$lambda$28$lambda$27;
                }
            })), 12, null);
            return new StoriesContentUIModel("thematics", CollectionsKt.listOf((Object[]) pageArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit thematics$lambda$28$lambda$27(Function2 function2, StoriesContentType.Thematics thematics) {
            function2.invoke(thematics.getThematicJourneyEnabled() ? new AppRoute.RouteToProductIntroPage(com.moneyfarm.sections.productintro.ProductIntroType.THEMATICS) : null, IStoriesContentTracking.CTA.Primary);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: StoriesContentUIModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Hint;", "", "prevLabel", "", "nextLabel", "disable", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getPrevLabel", "()Ljava/lang/String;", "getNextLabel", "getDisable", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Hint {
        public static final int $stable = 0;
        private final Function0<Unit> disable;
        private final String nextLabel;
        private final String prevLabel;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Hint copy$default(Hint hint, String str, String str2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hint.prevLabel;
            }
            if ((i & 2) != 0) {
                str2 = hint.nextLabel;
            }
            if ((i & 4) != 0) {
                function0 = hint.disable;
            }
            return hint.copy(str, str2, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPrevLabel() {
            return this.prevLabel;
        }

        /* renamed from: component2, reason: from getter */
        public final String getNextLabel() {
            return this.nextLabel;
        }

        public final Function0<Unit> component3() {
            return this.disable;
        }

        public final Hint copy(String prevLabel, String nextLabel, Function0<Unit> disable) {
            Intrinsics.checkNotNullParameter(prevLabel, "prevLabel");
            Intrinsics.checkNotNullParameter(nextLabel, "nextLabel");
            Intrinsics.checkNotNullParameter(disable, "disable");
            return new Hint(prevLabel, nextLabel, disable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hint)) {
                return false;
            }
            Hint hint = (Hint) other;
            return Intrinsics.areEqual(this.prevLabel, hint.prevLabel) && Intrinsics.areEqual(this.nextLabel, hint.nextLabel) && Intrinsics.areEqual(this.disable, hint.disable);
        }

        public int hashCode() {
            return (((this.prevLabel.hashCode() * 31) + this.nextLabel.hashCode()) * 31) + this.disable.hashCode();
        }

        public String toString() {
            return "Hint(prevLabel=" + this.prevLabel + ", nextLabel=" + this.nextLabel + ", disable=" + this.disable + ")";
        }

        public Hint(String prevLabel, String nextLabel, Function0<Unit> disable) {
            Intrinsics.checkNotNullParameter(prevLabel, "prevLabel");
            Intrinsics.checkNotNullParameter(nextLabel, "nextLabel");
            Intrinsics.checkNotNullParameter(disable, "disable");
            this.prevLabel = prevLabel;
            this.nextLabel = nextLabel;
            this.disable = disable;
        }

        public final Function0<Unit> getDisable() {
            return this.disable;
        }

        public final String getNextLabel() {
            return this.nextLabel;
        }

        public final String getPrevLabel() {
            return this.prevLabel;
        }
    }

    /* compiled from: StoriesContentUIModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BV\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\b\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\b\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Ja\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\b\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R \u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\b\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Page;", "", "id", "", "markdown", "footer", "customContent", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "image", "Lcom/moneyfarm/ui/models/ImageModel;", "callToActions", "", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel$CTA;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lcom/moneyfarm/ui/models/ImageModel;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getMarkdown", "getFooter", "getCustomContent", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getImage", "()Lcom/moneyfarm/ui/models/ImageModel;", "getCallToActions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lcom/moneyfarm/ui/models/ImageModel;Ljava/util/List;)Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Page;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Page {
        public static final int $stable = 8;
        private final List<CTA> callToActions;
        private final Function2<Composer, Integer, Unit> customContent;
        private final String footer;
        private final String id;
        private final ImageModel image;
        private final String markdown;

        public static /* synthetic */ Page copy$default(Page page, String str, String str2, String str3, Function2 function2, ImageModel imageModel, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = page.id;
            }
            if ((i & 2) != 0) {
                str2 = page.markdown;
            }
            if ((i & 4) != 0) {
                str3 = page.footer;
            }
            if ((i & 8) != 0) {
                function2 = page.customContent;
            }
            if ((i & 16) != 0) {
                imageModel = page.image;
            }
            if ((i & 32) != 0) {
                list = page.callToActions;
            }
            ImageModel imageModel2 = imageModel;
            List list2 = list;
            return page.copy(str, str2, str3, function2, imageModel2, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        /* renamed from: component3, reason: from getter */
        public final String getFooter() {
            return this.footer;
        }

        public final Function2<Composer, Integer, Unit> component4() {
            return this.customContent;
        }

        /* renamed from: component5, reason: from getter */
        public final ImageModel getImage() {
            return this.image;
        }

        public final List<CTA> component6() {
            return this.callToActions;
        }

        public final Page copy(String id, String markdown, String footer, Function2<? super Composer, ? super Integer, Unit> customContent, ImageModel image, List<CTA> callToActions) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(callToActions, "callToActions");
            return new Page(id, markdown, footer, customContent, image, callToActions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Page)) {
                return false;
            }
            Page page = (Page) other;
            return Intrinsics.areEqual(this.id, page.id) && Intrinsics.areEqual(this.markdown, page.markdown) && Intrinsics.areEqual(this.footer, page.footer) && Intrinsics.areEqual(this.customContent, page.customContent) && Intrinsics.areEqual(this.image, page.image) && Intrinsics.areEqual(this.callToActions, page.callToActions);
        }

        public int hashCode() {
            int hashCode = ((this.id.hashCode() * 31) + this.markdown.hashCode()) * 31;
            String str = this.footer;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Function2<Composer, Integer, Unit> function2 = this.customContent;
            int hashCode3 = (hashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31;
            ImageModel imageModel = this.image;
            return ((hashCode3 + (imageModel != null ? imageModel.hashCode() : 0)) * 31) + this.callToActions.hashCode();
        }

        public String toString() {
            return "Page(id=" + this.id + ", markdown=" + this.markdown + ", footer=" + this.footer + ", customContent=" + this.customContent + ", image=" + this.image + ", callToActions=" + this.callToActions + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Page(String id, String markdown, String str, Function2<? super Composer, ? super Integer, Unit> function2, ImageModel imageModel, List<CTA> callToActions) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(callToActions, "callToActions");
            this.id = id;
            this.markdown = markdown;
            this.footer = str;
            this.customContent = function2;
            this.image = imageModel;
            this.callToActions = callToActions;
        }

        public final String getId() {
            return this.id;
        }

        public final String getMarkdown() {
            return this.markdown;
        }

        public final String getFooter() {
            return this.footer;
        }

        public final Function2<Composer, Integer, Unit> getCustomContent() {
            return this.customContent;
        }

        public final ImageModel getImage() {
            return this.image;
        }

        public /* synthetic */ Page(String str, String str2, String str3, Function2 function2, ImageModel imageModel, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : function2, (i & 16) != 0 ? null : imageModel, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final List<CTA> getCallToActions() {
            return this.callToActions;
        }
    }

    /* compiled from: StoriesContentUIModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentUIModel$CTA;", "", "label", "", "style", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "callback", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "getCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class CTA {
        public static final int $stable = 8;
        private final Function0<Unit> callback;
        private final String label;
        private final ButtonSimpleStyle style;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CTA copy$default(CTA cta, String str, ButtonSimpleStyle buttonSimpleStyle, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cta.label;
            }
            if ((i & 2) != 0) {
                buttonSimpleStyle = cta.style;
            }
            if ((i & 4) != 0) {
                function0 = cta.callback;
            }
            return cta.copy(str, buttonSimpleStyle, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final ButtonSimpleStyle getStyle() {
            return this.style;
        }

        public final Function0<Unit> component3() {
            return this.callback;
        }

        public final CTA copy(String label, ButtonSimpleStyle style, Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new CTA(label, style, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CTA)) {
                return false;
            }
            CTA cta = (CTA) other;
            return Intrinsics.areEqual(this.label, cta.label) && Intrinsics.areEqual(this.style, cta.style) && Intrinsics.areEqual(this.callback, cta.callback);
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + this.style.hashCode()) * 31) + this.callback.hashCode();
        }

        public String toString() {
            return "CTA(label=" + this.label + ", style=" + this.style + ", callback=" + this.callback + ")";
        }

        public CTA(String label, ButtonSimpleStyle style, Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.label = label;
            this.style = style;
            this.callback = callback;
        }

        public final Function0<Unit> getCallback() {
            return this.callback;
        }

        public final String getLabel() {
            return this.label;
        }

        public final ButtonSimpleStyle getStyle() {
            return this.style;
        }
    }
}
