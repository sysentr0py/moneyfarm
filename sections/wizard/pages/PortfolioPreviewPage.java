package com.moneyfarm.sections.wizard.pages;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.legacy.WizardDependency;
import com.moneyfarm.data.legacy.WizardNotification;
import com.moneyfarm.databinding.ScreenPortfolioPreviewBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewUnsuitableStateScreenBinding;
import com.moneyfarm.databinding.WizardPortfolioPreviewPageBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent;
import com.moneyfarm.sections.wizard.pages.MultiComponentPage;
import com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.VMGroup;
import com.moneyfarm.sections.wizard.viewmodels.components.VMNotification;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.moneyfarm.ui.HeroComponent;
import com.moneyfarm.ui.StickyCTAs;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.java.KoinJavaComponent;

/* compiled from: PortfolioPreviewPage.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0016H\u0014J\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002J5\u0010(\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010&2\u0012\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0-\"\u00020&H\u0002¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u00062\u0006\u0010%\u001a\u00020*H\u0014J\u001c\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00162\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0016H\u0014R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/PortfolioPreviewPage;", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage;", "<init>", "()V", "overriddenOnBackPressed", "Lkotlin/Function0;", "", "getOverriddenOnBackPressed", "()Lkotlin/jvm/functions/Function0;", "setOverriddenOnBackPressed", "(Lkotlin/jvm/functions/Function0;)V", "mAdapter", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "getMAdapter", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "setMAdapter", "(Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;)V", "getLayoutRes", "", "getBinding", "Lcom/moneyfarm/databinding/WizardPortfolioPreviewPageBinding;", "getWizardNotifications", "", "Lcom/moneyfarm/data/legacy/WizardNotification;", "mWizardNotifications", "", "getNotifications", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification;", "notifications", "getComponents", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "group", "Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup;", "onStop", "canGoBack", "", "getRelativeTop", "parent", "Landroid/view/View;", "child", "setupStickyTab", "innerStickyTabHolder", "Landroid/view/ViewGroup;", "stickyTab", "viewAnchors", "", "(Landroid/view/ViewGroup;Landroid/view/View;[Landroid/view/View;)V", "onCreateActionsViewHolder", "onActionsMapping", "Lcom/moneyfarm/sections/wizard/WizardManager$WizardActionsWrapper;", "actions", "PortfolioPreviewAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class PortfolioPreviewPage extends MultiComponentPage {
    public static final int $stable = 8;
    private MultiComponentPage.MultiComponentAdapter mAdapter = new PortfolioPreviewAdapter(new PortfolioPreviewPage$mAdapter$1(this), new PortfolioPreviewPage$mAdapter$2(this), new PortfolioPreviewPage$mAdapter$3(this), new PortfolioPreviewPage$mAdapter$4(this), new PortfolioPreviewPage$mAdapter$5(this));
    private final List<WizardNotification> mWizardNotifications = new ArrayList();
    private Function0<Unit> overriddenOnBackPressed;

    public final Function0<Unit> getOverriddenOnBackPressed() {
        return this.overriddenOnBackPressed;
    }

    public final void setOverriddenOnBackPressed(Function0<Unit> function0) {
        this.overriddenOnBackPressed = function0;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage, com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public MultiComponentPage.MultiComponentAdapter getMAdapter() {
        return this.mAdapter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage, com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate
    public void setMAdapter(MultiComponentPage.MultiComponentAdapter multiComponentAdapter) {
        Intrinsics.checkNotNullParameter(multiComponentAdapter, "<set-?>");
        this.mAdapter = multiComponentAdapter;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage
    public int getLayoutRes() {
        return R.layout.wizard_portfolio_preview_page;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WizardPortfolioPreviewPageBinding getBinding() {
        View view = getView();
        if (view != null) {
            return WizardPortfolioPreviewPageBinding.bind(view);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<WizardNotification> getWizardNotifications() {
        return this.mWizardNotifications;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage
    protected List<VMNotification> getNotifications(List<VMNotification> notifications) {
        List<WizardNotification> list = this.mWizardNotifications;
        list.clear();
        if (notifications != null) {
            Iterator<T> it = notifications.iterator();
            while (it.hasNext()) {
                list.add(((VMNotification) it.next()).getNotification());
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage
    protected List<VMComponent> getComponents(VMGroup group) {
        List<VMComponent> components;
        ArrayList arrayList = new ArrayList();
        if (group != null && (components = group.getComponents()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : components) {
                if (ArraysKt.contains(new WizardComponent.Type[]{WizardComponent.Type.Alert, WizardComponent.Type.GroupHeader, WizardComponent.Type.PortfolioRecommendationPreview}, ((VMComponent) obj).getType())) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Toolbar toolbar;
        FragmentActivity pageActivity = getPageActivity();
        if (pageActivity != null && (toolbar = (Toolbar) pageActivity.findViewById(R.id.toolbar)) != null) {
            toolbar.setBackgroundResource(R.drawable.toolbar_bg);
        }
        super.onStop();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage, com.moneyfarm.fragments.AbsPagerFragment
    public boolean canGoBack() {
        ViewGroup viewGroup;
        FragmentActivity pageActivity = getPageActivity();
        if (pageActivity != null && (viewGroup = (ViewGroup) pageActivity.findViewById(R.id.detailLayer)) != null && viewGroup.getChildCount() != 0) {
            Function0<Unit> function0 = this.overriddenOnBackPressed;
            if (function0 == null) {
                return true;
            }
            function0.invoke();
            return true;
        }
        return super.canGoBack();
    }

    private final int getRelativeTop(View parent, View child) {
        if (Intrinsics.areEqual(child.getParent(), parent)) {
            return child.getTop();
        }
        int top = child.getTop();
        Object parent2 = child.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        return top + getRelativeTop(parent, (View) parent2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public final void setupStickyTab(final ViewGroup innerStickyTabHolder, final View stickyTab, View... viewAnchors) {
        final View pageFragmentVew;
        int i;
        if (innerStickyTabHolder == null || stickyTab == null || (pageFragmentVew = getPageFragmentVew()) == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) pageFragmentVew.findViewById(R.id.contentWrapper);
        if (viewGroup != null) {
            ViewGroup viewGroup2 = viewGroup;
            VMComponent vMComponent = (VMComponent) CollectionsKt.firstOrNull((List) getMAdapter().getMComponents());
            if ((vMComponent != null ? vMComponent.getType() : null) == WizardComponent.Type.PortfolioRecommendationPreview && getMAdapter().getMNotifications().isEmpty()) {
                i = R.dimen.CommonMargin0;
            } else {
                i = R.dimen.CommonMargin12;
            }
            isNotAttached.setupPadding$default(viewGroup2, null, Integer.valueOf(i), null, null, 13, null);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ArraysKt.first(viewAnchors);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = ((View) objectRef.element).getTop();
        final WizardPortfolioPreviewPageBinding bind = WizardPortfolioPreviewPageBinding.bind(pageFragmentVew);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        final ScrollView scrollView = (ScrollView) bind.getRoot().findViewById(R.id.scrollContainer);
        final View[] viewArr = viewAnchors;
        View.OnScrollChangeListener onScrollChangeListener = new View.OnScrollChangeListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$$ExternalSyntheticLambda0
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                PortfolioPreviewPage.setupStickyTab$lambda$10$setupScroll(stickyTab, this, pageFragmentVew, innerStickyTabHolder, bind, scrollView, viewArr, objectRef, intRef, i3);
            }
        };
        final View view = stickyTab;
        final ScrollView scrollView2 = scrollView;
        final WizardPortfolioPreviewPageBinding wizardPortfolioPreviewPageBinding = bind;
        final ViewGroup viewGroup3 = innerStickyTabHolder;
        final View view2 = pageFragmentVew;
        scrollView2.setOnScrollChangeListener(onScrollChangeListener);
        ViewGroup viewGroup4 = viewGroup3;
        if (viewGroup4.isLaidOut() && !viewGroup4.isLayoutRequested()) {
            setupStickyTab$lambda$10$setupScroll(view, this, view2, viewGroup3, wizardPortfolioPreviewPageBinding, scrollView2, viewArr, objectRef, intRef, scrollView2.getScrollY());
            intRef = intRef;
            objectRef = objectRef;
            viewArr = viewArr;
            wizardPortfolioPreviewPageBinding = wizardPortfolioPreviewPageBinding;
            scrollView2 = scrollView2;
            view2 = view2;
            viewGroup3 = viewGroup3;
            view = view;
        } else {
            viewGroup4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$setupStickyTab$lambda$10$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view3, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view3.removeOnLayoutChangeListener(this);
                    View view4 = view;
                    PortfolioPreviewPage portfolioPreviewPage = this;
                    View view5 = view2;
                    ViewGroup viewGroup5 = viewGroup3;
                    WizardPortfolioPreviewPageBinding wizardPortfolioPreviewPageBinding2 = wizardPortfolioPreviewPageBinding;
                    ScrollView scrollView3 = scrollView2;
                    PortfolioPreviewPage.setupStickyTab$lambda$10$setupScroll(view4, portfolioPreviewPage, view5, viewGroup5, wizardPortfolioPreviewPageBinding2, scrollView3, viewArr, objectRef, intRef, scrollView3.getScrollY());
                }
            });
        }
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                PortfolioPreviewPage.setupStickyTab$lambda$10$lambda$8(scrollView2, view, this, view2, viewGroup3, wizardPortfolioPreviewPageBinding, viewArr, objectRef, intRef, view3, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        ((ViewGroup) scrollView2.findViewById(R.id.contentWrapper)).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                PortfolioPreviewPage.setupStickyTab$lambda$10$lambda$9(scrollView2, intRef, objectRef, view3, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.view.View] */
    public static final void setupStickyTab$lambda$10$setupScroll(View view, PortfolioPreviewPage portfolioPreviewPage, View view2, ViewGroup viewGroup, WizardPortfolioPreviewPageBinding wizardPortfolioPreviewPageBinding, ScrollView scrollView, View[] viewArr, Ref.ObjectRef<View> objectRef, Ref.IntRef intRef, int i) {
        Toolbar toolbar;
        Toolbar toolbar2;
        Toolbar toolbar3;
        if (view.getLayoutParams().height == 0) {
            FragmentActivity pageActivity = portfolioPreviewPage.getPageActivity();
            if (pageActivity != null && (toolbar3 = (Toolbar) pageActivity.findViewById(R.id.toolbar)) != null) {
                toolbar3.setBackgroundResource(R.drawable.toolbar_bg);
            }
        } else if (i >= portfolioPreviewPage.getRelativeTop(view2, viewGroup)) {
            if (Intrinsics.areEqual(view.getParent(), viewGroup)) {
                viewGroup.removeView(view);
                wizardPortfolioPreviewPageBinding.outerStickyTabHolder.addView(view);
                FragmentActivity pageActivity2 = portfolioPreviewPage.getPageActivity();
                if (pageActivity2 != null && (toolbar2 = (Toolbar) pageActivity2.findViewById(R.id.toolbar)) != null) {
                    toolbar2.setBackgroundResource(R.drawable.toolbar_bg_borderless);
                }
            }
        } else if (Intrinsics.areEqual(view.getParent(), wizardPortfolioPreviewPageBinding.outerStickyTabHolder)) {
            wizardPortfolioPreviewPageBinding.outerStickyTabHolder.removeView(view);
            viewGroup.addView(view);
            FragmentActivity pageActivity3 = portfolioPreviewPage.getPageActivity();
            if (pageActivity3 != null && (toolbar = (Toolbar) pageActivity3.findViewById(R.id.toolbar)) != null) {
                toolbar.setBackgroundResource(R.drawable.toolbar_bg);
            }
        }
        Intrinsics.checkNotNull(scrollView);
        int relativeTop = i - portfolioPreviewPage.getRelativeTop(scrollView, (View) ArraysKt.first(viewArr));
        IntRange intRange = new IntRange(scrollView.getTop(), scrollView.getBottom());
        for (?? r4 : viewArr) {
            if (r4.getVisibility() != 8) {
                int first = intRange.getFirst();
                int last = intRange.getLast();
                int top = r4.getTop() - relativeTop;
                if (first <= top && top <= last) {
                    int first2 = intRange.getFirst();
                    int last2 = intRange.getLast();
                    int top2 = objectRef.element.getTop() - relativeTop;
                    if (first2 > top2 || top2 > last2 || r4.getTop() <= objectRef.element.getTop()) {
                        objectRef.element = r4;
                    }
                }
            }
            intRef.element = objectRef.element.getTop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupStickyTab$lambda$10$lambda$8(ScrollView scrollView, View view, PortfolioPreviewPage portfolioPreviewPage, View view2, ViewGroup viewGroup, WizardPortfolioPreviewPageBinding wizardPortfolioPreviewPageBinding, View[] viewArr, Ref.ObjectRef objectRef, Ref.IntRef intRef, View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        setupStickyTab$lambda$10$setupScroll(view, portfolioPreviewPage, view2, viewGroup, wizardPortfolioPreviewPageBinding, scrollView, viewArr, objectRef, intRef, scrollView.getScrollY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setupStickyTab$lambda$10$lambda$9(ScrollView scrollView, Ref.IntRef intRef, Ref.ObjectRef objectRef, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        scrollView.scrollTo(0, scrollView.getScrollY() - (intRef.element - ((View) objectRef.element).getTop()));
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage
    protected void onCreateActionsViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Iterator<Integer> it = RangesKt.until(getMAdapter().getFirstActionPosition(), getMAdapter().getGlobalSize()).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            WizardPortfolioPreviewPageBinding binding = getBinding();
            StickyCTAs stickyCTAs = binding != null ? binding.portfolioPreviewStickyCta : null;
            Intrinsics.checkNotNull(stickyCTAs);
            PortfolioPreviewAdapter.StickyCtaViewHolder stickyCtaViewHolder = new PortfolioPreviewAdapter.StickyCtaViewHolder(stickyCTAs, this);
            getMViewHolders().add(stickyCtaViewHolder);
            getMAdapter().onBindViewHolder(stickyCtaViewHolder, nextInt);
        }
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage
    protected List<WizardManager.WizardActionsWrapper> onActionsMapping(List<WizardManager.WizardActionsWrapper> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        List<WizardManager.WizardActionsWrapper> list = actions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((WizardManager.WizardActionsWrapper) it.next()).getActions());
        }
        return CollectionsKt.listOf(new WizardManager.WizardActionsWrapper(CollectionsKt.flatten(arrayList)));
    }

    /* compiled from: PortfolioPreviewPage.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u00013BÏ\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003\u00129\u0010\n\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b0\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000e0\u000b\u0012W\u0010\u0012\u001aS\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0017\u0012\u001b\u0012\u0019\u0012\u0006\b\u0001\u0012\u00020\u00160\u0018¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016H\u0002J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0016H\u0002J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016H\u0002J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020/H\u0016R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dRb\u0010\u0012\u001aS\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0017\u0012\u001b\u0012\u0019\u0012\u0006\b\u0001\u0012\u00020\u00160\u0018¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/PortfolioPreviewPage$PortfolioPreviewAdapter;", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$MultiComponentAdapter;", "getPageBinding", "Lkotlin/Function0;", "Lcom/moneyfarm/databinding/WizardPortfolioPreviewPageBinding;", "getPageActivity", "Landroidx/fragment/app/FragmentActivity;", "getWizardNotifications", "", "Lcom/moneyfarm/data/legacy/WizardNotification;", "onContinue", "Lkotlin/Function1;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "", "Lkotlin/ParameterName;", "name", UrlHandler.ACTION, "setupStickyTab", "Lkotlin/Function3;", "Landroid/view/ViewGroup;", "innerStickyTabHolder", "Landroid/view/View;", "stickyTab", "", "viewAnchors", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "getGetPageBinding", "()Lkotlin/jvm/functions/Function0;", "getGetPageActivity", "getGetWizardNotifications", "getSetupStickyTab", "()Lkotlin/jvm/functions/Function3;", "animateOut", "hide", "show", "animateIn", "animateViews", "mLiveDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData;", "onCreateViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "viewType", "", "onBindViewHolder", "holder", "position", "StickyCtaViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioPreviewAdapter extends MultiComponentPage.MultiComponentAdapter {
        public static final int $stable = 8;
        private final Function0<FragmentActivity> getPageActivity;
        private final Function0<WizardPortfolioPreviewPageBinding> getPageBinding;
        private final Function0<List<WizardNotification>> getWizardNotifications;
        private final Observer<LiveDataResult<VMPortfolioPreview.ResultData>> mLiveDataObserver;
        private final Function3<ViewGroup, View, View[], Unit> setupStickyTab;

        /* compiled from: PortfolioPreviewPage.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WizardComponent.Type.values().length];
                try {
                    iArr[WizardComponent.Type.PortfolioRecommendationPreview.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final Function0<WizardPortfolioPreviewPageBinding> getGetPageBinding() {
            return this.getPageBinding;
        }

        public final Function0<FragmentActivity> getGetPageActivity() {
            return this.getPageActivity;
        }

        public final Function0<List<WizardNotification>> getGetWizardNotifications() {
            return this.getWizardNotifications;
        }

        public final Function3<ViewGroup, View, View[], Unit> getSetupStickyTab() {
            return this.setupStickyTab;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioPreviewAdapter(Function0<WizardPortfolioPreviewPageBinding> getPageBinding, Function0<? extends FragmentActivity> getPageActivity, Function0<? extends List<WizardNotification>> getWizardNotifications, Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> onContinue, Function3<? super ViewGroup, ? super View, ? super View[], Unit> setupStickyTab) {
            super(onContinue);
            Intrinsics.checkNotNullParameter(getPageBinding, "getPageBinding");
            Intrinsics.checkNotNullParameter(getPageActivity, "getPageActivity");
            Intrinsics.checkNotNullParameter(getWizardNotifications, "getWizardNotifications");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Intrinsics.checkNotNullParameter(setupStickyTab, "setupStickyTab");
            this.getPageBinding = getPageBinding;
            this.getPageActivity = getPageActivity;
            this.getWizardNotifications = getWizardNotifications;
            this.setupStickyTab = setupStickyTab;
            this.mLiveDataObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PortfolioPreviewPage.PortfolioPreviewAdapter.mLiveDataObserver$lambda$16(PortfolioPreviewPage.PortfolioPreviewAdapter.this, (LiveDataResult) obj);
                }
            };
        }

        private final void animateOut(final View hide, final View show) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(new AccelerateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$$ExternalSyntheticLambda3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PortfolioPreviewPage.PortfolioPreviewAdapter.animateOut$lambda$2$lambda$0(hide, valueAnimator);
                }
            });
            Intrinsics.checkNotNull(ofFloat);
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$animateOut$lambda$2$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PortfolioPreviewPage.PortfolioPreviewAdapter.this.animateIn(show);
                }
            });
            ofFloat.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void animateOut$lambda$2$lambda$0(View view, ValueAnimator it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void animateIn(final View show) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(350L);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PortfolioPreviewPage.PortfolioPreviewAdapter.animateIn$lambda$5$lambda$3(show, valueAnimator);
                }
            });
            Intrinsics.checkNotNull(ofFloat);
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$animateIn$lambda$5$$inlined$doOnStart$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    show.setAlpha(0.0f);
                    show.setVisibility(0);
                }
            });
            ofFloat.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void animateIn$lambda$5$lambda$3(View view, ValueAnimator it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mLiveDataObserver$lambda$16(PortfolioPreviewAdapter portfolioPreviewAdapter, LiveDataResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WizardPortfolioPreviewPageBinding invoke = portfolioPreviewAdapter.getPageBinding.invoke();
            if (invoke != null) {
                if (it instanceof LiveDataResult.Success) {
                    final VMPortfolioPreview.ResultData resultData = (VMPortfolioPreview.ResultData) ((LiveDataResult.Success) it).getData();
                    if (resultData instanceof VMPortfolioPreview.ResultData.LoadingData) {
                        VMPortfolioPreview.ResultData.LoadingData loadingData = (VMPortfolioPreview.ResultData.LoadingData) resultData;
                        if (loadingData.getShow()) {
                            ((ScrollView) invoke.getRoot().findViewById(R.id.scrollContainer)).scrollTo(0, 0);
                            HeroComponent heroComponent = invoke.portfolioPreviewLoadingLayer.portfolioPreviewLoadingLayerHero;
                            heroComponent.setBGRes(com.moneyfarm.designSystem.R.color.SpaceSecondaryRegular);
                            heroComponent.setImageRes(loadingData.getHeaderImage());
                            heroComponent.setTitle(loadingData.getHeaderTitle());
                            NotificationView notificationView = invoke.portfolioPreviewLoadingLayer.portfolioPreviewLoadingLayerStep1;
                            notificationView.setTitle(loadingData.getStep1Title());
                            notificationView.setText(loadingData.getStep1Subtitle());
                            notificationView.changeStyle(loadingData.getStep1Type());
                            NotificationView notificationView2 = invoke.portfolioPreviewLoadingLayer.portfolioPreviewLoadingLayerStep2;
                            notificationView2.setTitle(loadingData.getStep2Title());
                            notificationView2.setText(loadingData.getStep2Subtitle());
                            notificationView2.changeStyle(loadingData.getStep2Type());
                            NotificationView notificationView3 = invoke.portfolioPreviewLoadingLayer.portfolioPreviewLoadingLayerStep3;
                            notificationView3.setTitle(loadingData.getStep3Title());
                            notificationView3.setText(loadingData.getStep3Subtitle());
                            notificationView3.changeStyle(loadingData.getStep3Type());
                            NotificationView notificationView4 = invoke.portfolioPreviewLoadingLayer.portfolioPreviewLoadingLayerStep4;
                            notificationView4.setTitle(loadingData.getStep4Title());
                            notificationView4.setText(loadingData.getStep4Subtitle());
                            notificationView4.changeStyle(loadingData.getStep4Type());
                            notificationView4.setCTA(loadingData.getStep4CtaLabel(), new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$$ExternalSyntheticLambda4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PortfolioPreviewPage.PortfolioPreviewAdapter.mLiveDataObserver$lambda$16$lambda$15$lambda$11$lambda$10(VMPortfolioPreview.ResultData.this, view);
                                }
                            });
                            ConstraintLayout portfolioPreviewContent = invoke.portfolioPreviewContent;
                            Intrinsics.checkNotNullExpressionValue(portfolioPreviewContent, "portfolioPreviewContent");
                            LinearLayout root = invoke.portfolioPreviewLoadingLayer.getRoot();
                            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                            portfolioPreviewAdapter.animateViews(portfolioPreviewContent, root);
                            return;
                        }
                        LinearLayout root2 = invoke.portfolioPreviewLoadingLayer.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                        ConstraintLayout portfolioPreviewContent2 = invoke.portfolioPreviewContent;
                        Intrinsics.checkNotNullExpressionValue(portfolioPreviewContent2, "portfolioPreviewContent");
                        portfolioPreviewAdapter.animateViews(root2, portfolioPreviewContent2);
                        return;
                    }
                    if (resultData instanceof VMPortfolioPreview.ResultData.PreviewStateData) {
                        LinearLayout root3 = invoke.portfolioPreviewLoadingLayer.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                        ConstraintLayout portfolioPreviewContent3 = invoke.portfolioPreviewContent;
                        Intrinsics.checkNotNullExpressionValue(portfolioPreviewContent3, "portfolioPreviewContent");
                        portfolioPreviewAdapter.animateViews(root3, portfolioPreviewContent3);
                        return;
                    }
                    if (!(resultData instanceof VMPortfolioPreview.ResultData.UnsuitableData)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LinearLayout root4 = invoke.portfolioPreviewLoadingLayer.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
                    ScreenPortfolioPreviewUnsuitableStateScreenBinding screenPortfolioPreviewUnsuitableStateScreenBinding = invoke.portfolioPreviewUnsuitableSuggestionsLayer;
                    VMPortfolioPreview.ResultData.UnsuitableData unsuitableData = (VMPortfolioPreview.ResultData.UnsuitableData) resultData;
                    screenPortfolioPreviewUnsuitableStateScreenBinding.unsuitableStateHeader.setTitle(unsuitableData.getHeaderTitle(), 1);
                    HeaderBaseMarkdown.setMarkdown$default(screenPortfolioPreviewUnsuitableStateScreenBinding.unsuitableStateHeader, unsuitableData.getHeaderMarkdown(), 1, null, 4, null);
                    screenPortfolioPreviewUnsuitableStateScreenBinding.unsuitableStateHeader.setIcon(unsuitableData.getHeaderImage(), 1);
                    HeaderIconMarkdown headerIconMarkdown = screenPortfolioPreviewUnsuitableStateScreenBinding.unsuitableStateHeader;
                    int i = R.dimen.CommonMargin24;
                    int i2 = R.dimen.CommonMargin12;
                    headerIconMarkdown.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(i), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(i2));
                    ButtonSimple.setText$default(screenPortfolioPreviewUnsuitableStateScreenBinding.unsuitableStateBackButton, unsuitableData.getBackButtonLabel(), false, 2, null);
                    screenPortfolioPreviewUnsuitableStateScreenBinding.unsuitableStateBackButton.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
                    screenPortfolioPreviewUnsuitableStateScreenBinding.unsuitableStateBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$$ExternalSyntheticLambda5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PortfolioPreviewPage.PortfolioPreviewAdapter.mLiveDataObserver$lambda$16$lambda$15$lambda$14$lambda$13(VMPortfolioPreview.ResultData.this, view);
                        }
                    });
                    ConstraintLayout root5 = screenPortfolioPreviewUnsuitableStateScreenBinding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root5, "with(...)");
                    portfolioPreviewAdapter.animateViews(root4, root5);
                    return;
                }
                if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure) && !(it instanceof LiveDataResult.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mLiveDataObserver$lambda$16$lambda$15$lambda$11$lambda$10(VMPortfolioPreview.ResultData resultData, View view) {
            ((VMPortfolioPreview.ResultData.LoadingData) resultData).getStepErrorCtaCallback().invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mLiveDataObserver$lambda$16$lambda$15$lambda$14$lambda$13(VMPortfolioPreview.ResultData resultData, View view) {
            Pair<WizardAction, Function1<WizardAction, Unit>> onBackAction = ((VMPortfolioPreview.ResultData.UnsuitableData) resultData).getOnBackAction();
            onBackAction.component2().invoke(onBackAction.component1());
        }

        @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.MultiComponentAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            WizardComponent.Type type = (WizardComponent.Type) CollectionsKt.getOrNull(WizardComponent.Type.getEntries(), viewType);
            if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
                return (RecyclerView.ViewHolder) KoinJavaComponent.get$default(PortfolioPreviewComponent.class, null, new Function0() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ParametersHolder onCreateViewHolder$lambda$17;
                        onCreateViewHolder$lambda$17 = PortfolioPreviewPage.PortfolioPreviewAdapter.onCreateViewHolder$lambda$17(parent, this);
                        return onCreateViewHolder$lambda$17;
                    }
                }, 2, null);
            }
            return super.onCreateViewHolder(parent, viewType);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder onCreateViewHolder$lambda$17(ViewGroup viewGroup, PortfolioPreviewAdapter portfolioPreviewAdapter) {
            return ParametersHolderKt.parametersOf(viewGroup, portfolioPreviewAdapter.getMParent());
        }

        @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.MultiComponentAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof PortfolioPreviewComponent) {
                VMComponent vMComponent = getMComponents().get(getComponentPosition(position));
                VMPortfolioPreview vMPortfolioPreview = vMComponent instanceof VMPortfolioPreview ? (VMPortfolioPreview) vMComponent : null;
                if (vMPortfolioPreview != null) {
                    vMPortfolioPreview.setDefaultManagement();
                    vMPortfolioPreview.setWizardNotifications(this.getWizardNotifications.invoke());
                    vMPortfolioPreview.getLiveData().removeObserver(this.mLiveDataObserver);
                    FragmentActivity invoke = this.getPageActivity.invoke();
                    if (invoke != null) {
                        Toolbar toolbar = (Toolbar) invoke.findViewById(R.id.toolbar);
                        if (toolbar != null) {
                            toolbar.setTitle(vMPortfolioPreview.getPortfolioPreviewTitle());
                        }
                        vMPortfolioPreview.getLiveData().observe(invoke, this.mLiveDataObserver);
                    }
                }
                super.onBindViewHolder(holder, position);
                ScreenPortfolioPreviewBinding bind = ScreenPortfolioPreviewBinding.bind(holder.itemView);
                Function3<ViewGroup, View, View[], Unit> function3 = this.setupStickyTab;
                FrameLayout frameLayout = bind.innerStickyTabHolder;
                LinearLayout root = bind.portfolioPreviewSwitcher.getRoot();
                LinearLayout root2 = bind.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                LinearLayout root3 = bind.portfolioPreviewComposition.getRoot();
                Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                CardView root4 = bind.portfolioComponentsBreakdown.getRoot();
                Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
                NotificationView notificationPortfolioIsDraft = bind.notificationPortfolioIsDraft;
                Intrinsics.checkNotNullExpressionValue(notificationPortfolioIsDraft, "notificationPortfolioIsDraft");
                LinearLayout root5 = bind.portfolioPreviewPerformance.getRoot();
                Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
                LinearLayout root6 = bind.portfolioPreviewDetails.getRoot();
                Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
                LinearLayout root7 = bind.portfolioPreviewCostsAndCharges.getRoot();
                Intrinsics.checkNotNullExpressionValue(root7, "getRoot(...)");
                LinearLayout root8 = bind.portfolioPreviewPackages.getRoot();
                Intrinsics.checkNotNullExpressionValue(root8, "getRoot(...)");
                LinearLayout root9 = bind.portfolioPreviewStoryAdvantagesByProductType.getRoot();
                Intrinsics.checkNotNullExpressionValue(root9, "getRoot(...)");
                LinearLayout root10 = bind.portfolioPreviewStoryAdvantagesMfm.getRoot();
                Intrinsics.checkNotNullExpressionValue(root10, "getRoot(...)");
                LinearLayout root11 = bind.portfolioPreviewSupport.getRoot();
                Intrinsics.checkNotNullExpressionValue(root11, "getRoot(...)");
                function3.invoke(frameLayout, root, new ViewGroup[]{root2, root3, root4, notificationPortfolioIsDraft, root5, root6, root7, root8, root9, root10, root11});
                Intrinsics.checkNotNull(bind);
                return;
            }
            if (holder instanceof StickyCtaViewHolder) {
                ((StickyCtaViewHolder) holder).setup(getMActions().get(getActionPosition(position)));
            } else {
                super.onBindViewHolder(holder, position);
            }
        }

        /* compiled from: PortfolioPreviewPage.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/PortfolioPreviewPage$PortfolioPreviewAdapter$StickyCtaViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Lcom/moneyfarm/ui/StickyCTAs;", "parent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Lcom/moneyfarm/ui/StickyCTAs;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "getView", "()Lcom/moneyfarm/ui/StickyCTAs;", "getParent", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "satisfiesDependencies", "", "Lcom/moneyfarm/data/legacy/WizardAction;", "setup", "", "wizardActionsWrapper", "Lcom/moneyfarm/sections/wizard/WizardManager$WizardActionsWrapper;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class StickyCtaViewHolder extends RecyclerView.ViewHolder {
            public static final int $stable = 8;
            private final MultiComponentPageDelegate parent;
            private final StickyCTAs view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StickyCtaViewHolder(StickyCTAs view, MultiComponentPageDelegate parent) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.view = view;
                this.parent = parent;
            }

            public final MultiComponentPageDelegate getParent() {
                return this.parent;
            }

            public final StickyCTAs getView() {
                return this.view;
            }

            private final boolean satisfiesDependencies(WizardAction wizardAction, MultiComponentPageDelegate multiComponentPageDelegate) {
                List<WizardDependency> dependsOn = wizardAction.getDependsOn();
                if (dependsOn == null) {
                    return true;
                }
                for (WizardDependency wizardDependency : dependsOn) {
                    String field = wizardDependency.getField();
                    if (!wizardDependency.validate(field != null ? multiComponentPageDelegate.getManager().getValue(field) : null)) {
                        return false;
                    }
                }
                return true;
            }

            public final void setup(WizardManager.WizardActionsWrapper wizardActionsWrapper) {
                Intrinsics.checkNotNullParameter(wizardActionsWrapper, "wizardActionsWrapper");
                Iterator<T> it = wizardActionsWrapper.getActions().iterator();
                while (it.hasNext()) {
                    final Pair pair = (Pair) it.next();
                    if (((WizardAction) pair.getFirst()).getType() == WizardAction.Type.Primary && satisfiesDependencies((WizardAction) pair.getFirst(), this.parent)) {
                        Iterator<T> it2 = wizardActionsWrapper.getActions().iterator();
                        while (it2.hasNext()) {
                            final Pair pair2 = (Pair) it2.next();
                            if (((WizardAction) pair2.getFirst()).getType() == WizardAction.Type.Previous) {
                                StickyCTAs.setupComponent$default(this.view, new StickyCTAs.StickyCtaModel(MfS.INSTANCE.smithers(((WizardAction) pair.getFirst()).getTitle(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$StickyCtaViewHolder$$ExternalSyntheticLambda0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        PortfolioPreviewPage.PortfolioPreviewAdapter.StickyCtaViewHolder.setup$lambda$4(Pair.this, view);
                                    }
                                }), new StickyCTAs.StickyCtaModel(MfS.INSTANCE.smithers(((WizardAction) pair2.getFirst()).getTitle(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.pages.PortfolioPreviewPage$PortfolioPreviewAdapter$StickyCtaViewHolder$$ExternalSyntheticLambda1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        PortfolioPreviewPage.PortfolioPreviewAdapter.StickyCtaViewHolder.setup$lambda$5(Pair.this, view);
                                    }
                                }), null, 4, null);
                                return;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void setup$lambda$4(Pair pair, View view) {
                ((Function1) pair.getSecond()).invoke(pair.getFirst());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void setup$lambda$5(Pair pair, View view) {
                ((Function1) pair.getSecond()).invoke(pair.getFirst());
            }
        }

        private final void animateViews(View hide, View show) {
            if (hide.getVisibility() == 0) {
                animateOut(hide, show);
            } else {
                if (show.getVisibility() == 0) {
                    return;
                }
                animateIn(show);
            }
        }
    }
}
