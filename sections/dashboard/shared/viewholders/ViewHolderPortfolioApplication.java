package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryInvestmentsPortfolioApplicationBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import com.moneyfarm.sections.dashboard.shared.models.UiModelNotification;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.OnBoardingContent;
import com.moneyfarm.ui.OnBoardingContentItem;
import com.moneyfarm.ui.common.AbsViewHolderSkeleton;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderPortfolioApplication.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\n\u001a\u00020\u000b*\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002J\"\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010J2\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002J\u0014\u0010\u001c\u001a\u00020\u000b*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\f\u0010\u001f\u001a\u00020 *\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolioApplication;", "Lcom/moneyfarm/ui/common/AbsViewHolderSkeleton;", "parent", "Landroid/view/ViewGroup;", "bindings", "Lcom/moneyfarm/databinding/EntryInvestmentsPortfolioApplicationBinding;", "skeletonLayoutRes", "", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/EntryInvestmentsPortfolioApplicationBinding;I)V", "applyCtaModel", "", "Lcom/moneyfarm/ui/ButtonSimple;", "modelCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "setItem", "applicationRow", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;", "updateBreadcrumbSection", SentryBaseEvent.JsonKeys.BREADCRUMBS, "", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb;", "isBreadcrumbExpanded", "", "updateExpandableStatus", "checkVisibility", "Lcom/moneyfarm/ui/OnBoardingContent;", "breadcrumbExpanded", "getStyle", "Lcom/moneyfarm/ui/OnBoardingContentItem$Style;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderPortfolioApplication extends AbsViewHolderSkeleton {
    private static final long ANIMATION_DURATION = 350;
    private final EntryInvestmentsPortfolioApplicationBinding bindings;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ViewHolderPortfolioApplication.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ViewHolderState.values().length];
            try {
                iArr[ViewHolderState.NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewHolderState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewHolderState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewHolderState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioApplicationRow.Breadcrumb.State.values().length];
            try {
                iArr2[PortfolioApplicationRow.Breadcrumb.State.Todo.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PortfolioApplicationRow.Breadcrumb.State.Progress.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PortfolioApplicationRow.Breadcrumb.State.Done.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$17$lambda$16(View view) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderPortfolioApplication(ViewGroup parent, EntryInvestmentsPortfolioApplicationBinding bindings, int i) {
        super(parent, r0, Integer.valueOf(i));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        CardView root = bindings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.bindings = bindings;
    }

    /* compiled from: ViewHolderPortfolioApplication.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolioApplication$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolioApplication;", "parent", "Landroid/view/ViewGroup;", "ANIMATION_DURATION", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderPortfolioApplication get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestmentsPortfolioApplicationBinding inflate = EntryInvestmentsPortfolioApplicationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderPortfolioApplication(parent, inflate, R.layout.entry_investments_portfolio_application_skeleton);
        }
    }

    private final void applyCtaModel(ButtonSimple buttonSimple, final UiModelCta uiModelCta, final Function1<? super UiModelCta.Action, Unit> function1) {
        if (uiModelCta == null) {
            buttonSimple.setOnClickListener(null);
            buttonSimple.setVisibility(8);
        } else {
            buttonSimple.setStyle(uiModelCta.getStyle());
            ButtonSimple.setText$default(buttonSimple, uiModelCta.getLabel(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderPortfolioApplication.applyCtaModel$lambda$0(Function1.this, uiModelCta, view);
                }
            });
            buttonSimple.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCtaModel$lambda$0(Function1 function1, UiModelCta uiModelCta, View view) {
        function1.invoke(uiModelCta.getAction());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setItem(final PortfolioApplicationRow applicationRow, Function1<? super UiModelCta.Action, Unit> onAction) {
        int i;
        UiModelLinkSimpleCta ctaDelete;
        int i2;
        Intrinsics.checkNotNullParameter(applicationRow, "applicationRow");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        View view = this.itemView;
        view.setOnClickListener(null);
        view.setClickable(false);
        LinearLayout linearLayout = this.bindings.notifications;
        linearLayout.removeAllViews();
        for (UiModelNotification uiModelNotification : applicationRow.getNotifications()) {
            Intrinsics.checkNotNull(linearLayout);
            DashboardViewHolderExtensionsKt.addNotification$default(linearLayout, uiModelNotification.getType(), uiModelNotification.getLabel(), uiModelNotification.getCtaLabel(), uiModelNotification.getCtaListener(), null, 16, null);
        }
        TextView investmentStrategy = this.bindings.investmentStrategy;
        Intrinsics.checkNotNullExpressionValue(investmentStrategy, "investmentStrategy");
        DSExtensionsKt.setTextAndHideIfEmpty(investmentStrategy, applicationRow.getInvestmentStrategy());
        TextView info = this.bindings.info;
        Intrinsics.checkNotNullExpressionValue(info, "info");
        DSExtensionsKt.setTextAndHideIfEmpty(info, applicationRow.getApplicationInfo());
        this.bindings.name.setText(applicationRow.getApplicationName());
        LinearLayout linearLayout2 = this.bindings.icons;
        linearLayout2.removeAllViews();
        Iterator<T> it = applicationRow.getIcons().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            IconInterface iconInterface = (IconInterface) pair.component1();
            int intValue = ((Number) pair.component2()).intValue();
            ImageView imageView = new ImageView(linearLayout2.getContext());
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(IconInterface.drawable$default(iconInterface, context, Unicons.Common.InfoCircle.getSize(), 0, intValue, 4, null));
            linearLayout2.addView(imageView);
        }
        ButtonSimple primaryCta = this.bindings.primaryCta;
        Intrinsics.checkNotNullExpressionValue(primaryCta, "primaryCta");
        applyCtaModel(primaryCta, applicationRow.getPrimaryCta(), onAction);
        ButtonSimple secondaryCta = this.bindings.secondaryCta;
        Intrinsics.checkNotNullExpressionValue(secondaryCta, "secondaryCta");
        applyCtaModel(secondaryCta, applicationRow.getSecondaryCta(), onAction);
        Space ctaSpacer = this.bindings.ctaSpacer;
        Intrinsics.checkNotNullExpressionValue(ctaSpacer, "ctaSpacer");
        Space space = ctaSpacer;
        ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
        ButtonSimple primaryCta2 = this.bindings.primaryCta;
        Intrinsics.checkNotNullExpressionValue(primaryCta2, "primaryCta");
        if (primaryCta2.getVisibility() == 0) {
            ButtonSimple secondaryCta2 = this.bindings.secondaryCta;
            Intrinsics.checkNotNullExpressionValue(secondaryCta2, "secondaryCta");
            if (secondaryCta2.getVisibility() == 0) {
                i = -1;
                layoutParams3.horizontalWeight = i;
                space.setLayoutParams(layoutParams2);
                LinkSimple linkSimple = this.bindings.ctaDelete;
                ctaDelete = applicationRow.getCtaDelete();
                if (ctaDelete == null) {
                    linkSimple.setStyle(ctaDelete.getStyle());
                    linkSimple.setText(ctaDelete.getLabel());
                    LinkSimple.setIcon$default(linkSimple, null, ctaDelete.getIcon(), 13, R.dimen.CommonMargin4, 1, null);
                    linkSimple.setOnClickListener(ctaDelete.getListener());
                    Intrinsics.checkNotNull(linkSimple);
                    linkSimple.setVisibility(0);
                } else {
                    Intrinsics.checkNotNull(linkSimple);
                    linkSimple.setVisibility(8);
                }
                i2 = WhenMappings.$EnumSwitchMapping$0[applicationRow.getViewHolderState().ordinal()];
                if (i2 != 1 || i2 == 2) {
                    showSkeleton();
                    CardView applicationEntryBreadcrumbsContainer = this.bindings.applicationEntryBreadcrumbsContainer;
                    Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsContainer, "applicationEntryBreadcrumbsContainer");
                    applicationEntryBreadcrumbsContainer.setVisibility(8);
                    View errorOverlay = this.bindings.errorOverlay;
                    Intrinsics.checkNotNullExpressionValue(errorOverlay, "errorOverlay");
                    errorOverlay.setVisibility(8);
                } else if (i2 == 3) {
                    hideSkeleton();
                    View errorOverlay2 = this.bindings.errorOverlay;
                    Intrinsics.checkNotNullExpressionValue(errorOverlay2, "errorOverlay");
                    errorOverlay2.setVisibility(8);
                    View view2 = this.itemView;
                    final Function1<View, Unit> onCardClick = applicationRow.getOnCardClick();
                    view2.setOnClickListener(onCardClick != null ? new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            Function1.this.invoke(view3);
                        }
                    } : null);
                    view2.setClickable(applicationRow.getOnCardClick() != null);
                    this.bindings.primaryCta.setEnabled(true);
                    this.bindings.secondaryCta.setEnabled(true);
                    List<PortfolioApplicationRow.Breadcrumb> breadcrumbs = applicationRow.getBreadcrumbs();
                    boolean isBreadcrumbExpanded = applicationRow.isBreadcrumbExpanded();
                    Function1<Boolean, Unit> updateExpandableStatus = applicationRow.getUpdateExpandableStatus();
                    if (updateExpandableStatus == null) {
                        updateExpandableStatus = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit item$lambda$13;
                                item$lambda$13 = ViewHolderPortfolioApplication.setItem$lambda$13(((Boolean) obj).booleanValue());
                                return item$lambda$13;
                            }
                        };
                    }
                    updateBreadcrumbSection(breadcrumbs, isBreadcrumbExpanded, updateExpandableStatus);
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    hideSkeleton();
                    CardView applicationEntryBreadcrumbsContainer2 = this.bindings.applicationEntryBreadcrumbsContainer;
                    Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsContainer2, "applicationEntryBreadcrumbsContainer");
                    applicationEntryBreadcrumbsContainer2.setVisibility(8);
                    this.bindings.primaryCta.setEnabled(false);
                    this.bindings.secondaryCta.setEnabled(false);
                    View errorOverlay3 = this.bindings.errorOverlay;
                    Intrinsics.checkNotNullExpressionValue(errorOverlay3, "errorOverlay");
                    errorOverlay3.setVisibility(0);
                    LinearLayout notifications = this.bindings.notifications;
                    Intrinsics.checkNotNullExpressionValue(notifications, "notifications");
                    DashboardViewHolderExtensionsKt.addNotification$default(notifications, NotificationType.Warning.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13391getDashboardPortfolioCardErrorMessageJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13390getDashboardPortfolioCardErrorCtaJxLJQgU(), new MfSParam[0]), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ViewHolderPortfolioApplication.setItem$lambda$14(PortfolioApplicationRow.this, view3);
                        }
                    }, 8, null);
                }
                LinearLayout linearLayout3 = this.bindings.notifications;
                Intrinsics.checkNotNull(linearLayout3);
                linearLayout3.setVisibility(!(linearLayout3.getChildCount() > 0) ? 0 : 8);
                View view3 = this.bindings.loadingOverlay;
                view3.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ViewHolderPortfolioApplication.setItem$lambda$17$lambda$16(view4);
                    }
                });
                Intrinsics.checkNotNull(view3);
                view3.setVisibility(applicationRow.isEnabled() ? 8 : 0);
            }
        }
        i = 1;
        layoutParams3.horizontalWeight = i;
        space.setLayoutParams(layoutParams2);
        LinkSimple linkSimple2 = this.bindings.ctaDelete;
        ctaDelete = applicationRow.getCtaDelete();
        if (ctaDelete == null) {
        }
        i2 = WhenMappings.$EnumSwitchMapping$0[applicationRow.getViewHolderState().ordinal()];
        if (i2 != 1) {
        }
        showSkeleton();
        CardView applicationEntryBreadcrumbsContainer3 = this.bindings.applicationEntryBreadcrumbsContainer;
        Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsContainer3, "applicationEntryBreadcrumbsContainer");
        applicationEntryBreadcrumbsContainer3.setVisibility(8);
        View errorOverlay4 = this.bindings.errorOverlay;
        Intrinsics.checkNotNullExpressionValue(errorOverlay4, "errorOverlay");
        errorOverlay4.setVisibility(8);
        LinearLayout linearLayout32 = this.bindings.notifications;
        Intrinsics.checkNotNull(linearLayout32);
        linearLayout32.setVisibility(!(linearLayout32.getChildCount() > 0) ? 0 : 8);
        View view32 = this.bindings.loadingOverlay;
        view32.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewHolderPortfolioApplication.setItem$lambda$17$lambda$16(view4);
            }
        });
        Intrinsics.checkNotNull(view32);
        view32.setVisibility(applicationRow.isEnabled() ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$13(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$14(PortfolioApplicationRow portfolioApplicationRow, View view) {
        portfolioApplicationRow.getRetryCallback().invoke();
    }

    private final void updateBreadcrumbSection(List<PortfolioApplicationRow.Breadcrumb> breadcrumbs, final boolean isBreadcrumbExpanded, final Function1<? super Boolean, Unit> updateExpandableStatus) {
        HugeIcons icon;
        CardView applicationEntryBreadcrumbsContainer = this.bindings.applicationEntryBreadcrumbsContainer;
        Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsContainer, "applicationEntryBreadcrumbsContainer");
        List<PortfolioApplicationRow.Breadcrumb> list = breadcrumbs;
        applicationEntryBreadcrumbsContainer.setVisibility(!list.isEmpty() ? 0 : 8);
        if (list.isEmpty()) {
            return;
        }
        Iterator<PortfolioApplicationRow.Breadcrumb> it = breadcrumbs.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getState() == PortfolioApplicationRow.Breadcrumb.State.Progress) {
                break;
            } else {
                i++;
            }
        }
        TextView applicationEntryBreadcrumbsTitle = this.bindings.applicationEntryBreadcrumbsTitle;
        Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsTitle, "applicationEntryBreadcrumbsTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(applicationEntryBreadcrumbsTitle, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13029getApplicationAccordionTitleJxLJQgU(), new MfSParam[0]));
        TextView applicationEntryBreadcrumbsTitleStepCounter = this.bindings.applicationEntryBreadcrumbsTitleStepCounter;
        Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsTitleStepCounter, "applicationEntryBreadcrumbsTitleStepCounter");
        DSExtensionsKt.setTextAndHideIfEmpty(applicationEntryBreadcrumbsTitleStepCounter, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13028getApplicationAccordionStepCounterJxLJQgU(), new MfSParam(MfSParam.Key.Step.INSTANCE, String.valueOf(i + 1)), new MfSParam((MfSParam.Key) MfSParam.Key.Total.INSTANCE, breadcrumbs.size())));
        Pair pair = TuplesKt.to(this.bindings.applicationEntryBreadcrumbsBubbles, this.bindings.applicationEntryBreadcrumbsChevron);
        Object component1 = pair.component1();
        Intrinsics.checkNotNullExpressionValue(component1, "component1(...)");
        final OnBoardingContent onBoardingContent = (OnBoardingContent) component1;
        Object component2 = pair.component2();
        Intrinsics.checkNotNullExpressionValue(component2, "component2(...)");
        final ImageView imageView = (ImageView) component2;
        HugeIcons.Companion companion = HugeIcons.INSTANCE;
        if (isBreadcrumbExpanded) {
            icon = companion.getIcon("arrow-up-01");
        } else {
            icon = companion.getIcon("arrow-down-01");
        }
        DSExtensionsKt.setUniconsIconAndHideIfEmpty$default(imageView, icon, Unicons.Common.AngleDown.getSize(), 0, com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular, 4, null);
        List<PortfolioApplicationRow.Breadcrumb> list2 = breadcrumbs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PortfolioApplicationRow.Breadcrumb breadcrumb = (PortfolioApplicationRow.Breadcrumb) obj;
            arrayList.add(new OnBoardingContent.ContentWrapper(getStyle(breadcrumb), String.valueOf(i3), MfS.INSTANCE.smithers(breadcrumb.getTitleKey(), new MfSParam[0]), null, null, 24, null));
            i2 = i3;
        }
        OnBoardingContent.setContent$default(onBoardingContent, null, null, arrayList, 0, 8, null);
        checkVisibility(onBoardingContent, isBreadcrumbExpanded);
        this.bindings.applicationEntryBreadcrumbsExpander.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderPortfolioApplication.updateBreadcrumbSection$lambda$22(isBreadcrumbExpanded, imageView, onBoardingContent, this, updateExpandableStatus, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateBreadcrumbSection$lambda$22(boolean z, ImageView imageView, final OnBoardingContent onBoardingContent, ViewHolderPortfolioApplication viewHolderPortfolioApplication, final Function1 function1, View view) {
        if (z) {
            isNotAttached.animateRotation(imageView, 0.0f, 180.0f, 350L);
            LinearLayout applicationEntryBreadcrumbsBubblesContainer = viewHolderPortfolioApplication.bindings.applicationEntryBreadcrumbsBubblesContainer;
            Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsBubblesContainer, "applicationEntryBreadcrumbsBubblesContainer");
            isNotAttached.animateAccordion(null, onBoardingContent, applicationEntryBreadcrumbsBubblesContainer, 350L, new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updateBreadcrumbSection$lambda$22$lambda$20;
                    updateBreadcrumbSection$lambda$22$lambda$20 = ViewHolderPortfolioApplication.updateBreadcrumbSection$lambda$22$lambda$20(OnBoardingContent.this, function1);
                    return updateBreadcrumbSection$lambda$22$lambda$20;
                }
            });
            return;
        }
        isNotAttached.animateRotation(imageView, 0.0f, -180.0f, 350L);
        LinearLayout applicationEntryBreadcrumbsBubblesContainer2 = viewHolderPortfolioApplication.bindings.applicationEntryBreadcrumbsBubblesContainer;
        Intrinsics.checkNotNullExpressionValue(applicationEntryBreadcrumbsBubblesContainer2, "applicationEntryBreadcrumbsBubblesContainer");
        isNotAttached.animateAccordion(onBoardingContent, null, applicationEntryBreadcrumbsBubblesContainer2, 350L, new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioApplication$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit updateBreadcrumbSection$lambda$22$lambda$21;
                updateBreadcrumbSection$lambda$22$lambda$21 = ViewHolderPortfolioApplication.updateBreadcrumbSection$lambda$22$lambda$21(OnBoardingContent.this, function1);
                return updateBreadcrumbSection$lambda$22$lambda$21;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateBreadcrumbSection$lambda$22$lambda$20(OnBoardingContent onBoardingContent, Function1 function1) {
        onBoardingContent.setVisibility(8);
        function1.invoke(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateBreadcrumbSection$lambda$22$lambda$21(OnBoardingContent onBoardingContent, Function1 function1) {
        onBoardingContent.setVisibility(0);
        function1.invoke(true);
        return Unit.INSTANCE;
    }

    private final void checkVisibility(OnBoardingContent onBoardingContent, boolean z) {
        onBoardingContent.setVisibility(z ? 0 : 8);
        onBoardingContent.setAlpha(z ? 1.0f : 0.0f);
    }

    private final OnBoardingContentItem.Style getStyle(PortfolioApplicationRow.Breadcrumb breadcrumb) {
        int i = WhenMappings.$EnumSwitchMapping$1[breadcrumb.getState().ordinal()];
        if (i == 1) {
            return OnBoardingContentItem.Style.Inactive;
        }
        if (i == 2) {
            return OnBoardingContentItem.Style.Active;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return OnBoardingContentItem.Style.Done;
    }
}
