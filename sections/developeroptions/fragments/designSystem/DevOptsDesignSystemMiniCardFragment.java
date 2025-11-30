package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.disk.DiskLruCache;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.thematics.ThemeDetailsActivity;
import com.moneyfarm.sections.thematics.models.ThemeType;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.MiniCard;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.ThemeSelector;
import com.onfido.android.sdk.capture.ui.camera.CaptureActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.PeerConnectionFactory;

/* compiled from: DevOptsDesignSystemMiniCardFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemMiniCardFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemMiniCardFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemMiniCard;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, PeerConnectionFactory.TRIAL_ENABLED);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final MiniCard.MiniCardAction miniCardAction = new MiniCard.MiniCardAction(context, null, 0, 6, null);
        miniCardAction.setCard(R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.sustainability.name", new MfSParam[0]), true, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$2$lambda$0(MiniCard.MiniCardAction.this, view);
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$2$lambda$1(MiniCard.MiniCardAction.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE);
        Unit unit = Unit.INSTANCE;
        addContent(parent, miniCardAction);
        addTitle(parent, "Disabled card");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final MiniCard.MiniCardAction miniCardAction2 = new MiniCard.MiniCardAction(context2, null, 0, 6, null);
        miniCardAction2.setCard(R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.social-and-demographic.name", new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$5$lambda$3(MiniCard.MiniCardAction.this, view);
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$5$lambda$4(MiniCard.MiniCardAction.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, miniCardAction2);
        addTitle(parent, "Long title + Badge");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        final MiniCard.MiniCardAction miniCardAction3 = new MiniCard.MiniCardAction(context3, null, 0, 6, null);
        miniCardAction3.setCard(R.drawable.product_illustration_jisa_small, "Badge", TagView.Style.Positive.INSTANCE, DSExtensionsKt.LOREM_IPSUM_LONG, true, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$8$lambda$6(MiniCard.MiniCardAction.this, view);
            }
        }, "CTA", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$8$lambda$7(MiniCard.MiniCardAction.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE);
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, miniCardAction3);
        addTitle(parent, "Long title no Badge");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        final MiniCard.MiniCardAction miniCardAction4 = new MiniCard.MiniCardAction(context4, null, 0, 6, null);
        miniCardAction4.setCard(R.drawable.product_illustration_jisa_small, null, TagView.Style.Positive.INSTANCE, DSExtensionsKt.LOREM_IPSUM_LONG, true, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$11$lambda$9(MiniCard.MiniCardAction.this, view);
            }
        }, "CTA", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$11$lambda$10(MiniCard.MiniCardAction.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE);
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, miniCardAction4);
        addTitle(parent, "Card without CTA");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        final MiniCard.MiniCardAction miniCardAction5 = new MiniCard.MiniCardAction(context5, null, 0, 6, null);
        MiniCard.MiniCardAction.setCard$default(miniCardAction5, R.drawable.product_illustration_jisa_small, null, TagView.Style.Positive.INSTANCE, DSExtensionsKt.LOREM_IPSUM_LONG, true, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$13$lambda$12(MiniCard.MiniCardAction.this, view);
            }
        }, null, null, null, CaptureActivity.RESULT_EXIT_USER_FLOW, null);
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, miniCardAction5);
        addTitle(parent, "Theme selector");
        addTitle(parent, "Disabled");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        final ThemeSelector themeSelector = new ThemeSelector(context6, null, 0, 6, null);
        themeSelector.setComponent(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15942getPortfolioRecommendationsReviewThemesTitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ThemeSelector.ThemeCard[]{new ThemeSelector.ThemeCard(DiskLruCache.VERSION, R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.sustainability.name", new MfSParam[0]), false, false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$20$lambda$14(ThemeSelector.this, view);
            }
        }, new ThemeSelector.ThemeCarouselItem.CtaButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$20$lambda$15(ThemeSelector.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE)), new ThemeSelector.ThemeCard(DiskLruCache.VERSION, R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13418getDashboardProductSignpostBadgeEsgOnlyJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.technology-innovation.name", new MfSParam[0]), false, false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$20$lambda$16(ThemeSelector.this, view);
            }
        }, new ThemeSelector.ThemeCarouselItem.CtaButton("Add", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$20$lambda$17(ThemeSelector.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE)), new ThemeSelector.ThemeCard(DiskLruCache.VERSION, R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13418getDashboardProductSignpostBadgeEsgOnlyJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.technology-innovation.name", new MfSParam[0]), false, false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$20$lambda$18(ThemeSelector.this, view);
            }
        }, new ThemeSelector.ThemeCarouselItem.CtaButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$20$lambda$19(ThemeSelector.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE))}), CollectionsKt.listOf(new ThemeSelector.AlertUI(NotificationType.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15941getPortfolioRecommendationsReviewThemesInfoJxLJQgU(), new MfSParam[0]))));
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, themeSelector);
        addTitle(parent, PeerConnectionFactory.TRIAL_ENABLED);
        Context context7 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        final ThemeSelector themeSelector2 = new ThemeSelector(context7, null, 0, 6, null);
        ThemeSelector.setComponent$default(themeSelector2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15942getPortfolioRecommendationsReviewThemesTitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ThemeSelector.ThemeCard[]{new ThemeSelector.ThemeCard(DiskLruCache.VERSION, R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.sustainability.name", new MfSParam[0]), true, false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$27$lambda$21(ThemeSelector.this, view);
            }
        }, new ThemeSelector.ThemeCarouselItem.CtaButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$27$lambda$22(ThemeSelector.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE)), new ThemeSelector.ThemeCard(DiskLruCache.VERSION, R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13418getDashboardProductSignpostBadgeEsgOnlyJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.technology-innovation.name", new MfSParam[0]), true, false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$27$lambda$23(ThemeSelector.this, view);
            }
        }, new ThemeSelector.ThemeCarouselItem.CtaButton("Add", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$27$lambda$24(ThemeSelector.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE)), new ThemeSelector.ThemeCard(DiskLruCache.VERSION, R.drawable.product_illustration_jisa_small, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13418getDashboardProductSignpostBadgeEsgOnlyJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE, MfS.INSTANCE.smithers("thematics.theme.social-and-demographic.name", new MfSParam[0]), true, false, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$27$lambda$25(ThemeSelector.this, view);
            }
        }, new ThemeSelector.ThemeCarouselItem.CtaButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17355getThematicsActionsAddJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemMiniCardFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemMiniCardFragment.setup$lambda$28$lambda$27$lambda$26(ThemeSelector.this, view);
            }
        }, ButtonSimple.Style.PrimarySmall.INSTANCE))}), null, 4, null);
        Unit unit7 = Unit.INSTANCE;
        addContent(parent, themeSelector2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$2$lambda$0(MiniCard.MiniCardAction miniCardAction, View view) {
        ThemeDetailsActivity.INSTANCE.launch(miniCardAction.getContext(), ThemeType.SUSTAINABILITY_AND_ENVIRONMENT.getId(), new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$2$lambda$1(MiniCard.MiniCardAction miniCardAction, View view) {
        Toast.makeText(miniCardAction.getContext(), "Added", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$5$lambda$3(MiniCard.MiniCardAction miniCardAction, View view) {
        ThemeDetailsActivity.INSTANCE.launch(miniCardAction.getContext(), ThemeType.SOCIAL_AND_DEMOGRAPHIC_SHIFT.getId(), new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$5$lambda$4(MiniCard.MiniCardAction miniCardAction, View view) {
        Toast.makeText(miniCardAction.getContext(), "Added", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$8$lambda$6(MiniCard.MiniCardAction miniCardAction, View view) {
        Toast.makeText(miniCardAction.getContext(), "Card click", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$8$lambda$7(MiniCard.MiniCardAction miniCardAction, View view) {
        Toast.makeText(miniCardAction.getContext(), "CTA click", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$11$lambda$9(MiniCard.MiniCardAction miniCardAction, View view) {
        Toast.makeText(miniCardAction.getContext(), "Card click", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$11$lambda$10(MiniCard.MiniCardAction miniCardAction, View view) {
        Toast.makeText(miniCardAction.getContext(), "CTA click", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$13$lambda$12(MiniCard.MiniCardAction miniCardAction, View view) {
        Toast.makeText(miniCardAction.getContext(), "Card click", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$20$lambda$14(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Open card details", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$20$lambda$15(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Added", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$20$lambda$16(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Open card details", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$20$lambda$17(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Added", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$20$lambda$18(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Open card details", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$20$lambda$19(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Added", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$27$lambda$21(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Open card details", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$27$lambda$22(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Added", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$27$lambda$23(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Open card details", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$27$lambda$24(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Added", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$27$lambda$25(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Open card details", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$28$lambda$27$lambda$26(ThemeSelector themeSelector, View view) {
        Toast.makeText(themeSelector.getContext(), "Added", 0).show();
    }
}
