package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.sections.wizard.WizardResourceImage;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMGroupHeader;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderBreadcrumbIntro;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.moneyfarm.ui.HeaderPromotion;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupHeaderComponent.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\r*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0015\u001a\u00020\r*\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0017\u001a\u00020\r*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/GroupHeaderComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "singleComponentModeEnabled", "", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "applyDefaultStyle", "Lcom/moneyfarm/ui/HeaderIconMarkdown;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMGroupHeader;", "wizardResource", "Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "applyPromotionStyle", "Lcom/moneyfarm/ui/HeaderPromotion;", "applyBreadcrumbIntroStyle", "Lcom/moneyfarm/ui/HeaderBreadcrumbIntro;", "setupWeights", "contentWeight", "", "header", "Lcom/moneyfarm/ui/HeaderBaseMarkdown;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class GroupHeaderComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;

    /* compiled from: GroupHeaderComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VMGroupHeader.Style.values().length];
            try {
                iArr[VMGroupHeader.Style.BreadcrumbIntro.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VMGroupHeader.Style.Promotional.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VMGroupHeader.Style.Default.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public boolean singleComponentModeEnabled() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ GroupHeaderComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GroupHeaderComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.itemView.setId(R.id.wizard_group_header_component);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMGroupHeader) {
            VMGroupHeader vMGroupHeader = (VMGroupHeader) component;
            WizardResourceImage headerIcon = vMGroupHeader.getHeaderIcon();
            this.binding.contentWrapper.removeAllViews();
            int i = WhenMappings.$EnumSwitchMapping$0[vMGroupHeader.getHeaderStyle().ordinal()];
            if (i == 1) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                HeaderBreadcrumbIntro headerBreadcrumbIntro = new HeaderBreadcrumbIntro(context, null, 2, null);
                this.binding.contentWrapper.addView(headerBreadcrumbIntro);
                applyBreadcrumbIntroStyle(headerBreadcrumbIntro, vMGroupHeader, headerIcon);
                return;
            }
            if (i == 2) {
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                HeaderPromotion headerPromotion = new HeaderPromotion(context2, null, 2, null);
                this.binding.contentWrapper.addView(headerPromotion);
                applyPromotionStyle(headerPromotion, vMGroupHeader, headerIcon);
                return;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            HeaderIconMarkdown headerIconMarkdown = new HeaderIconMarkdown(context3);
            this.binding.contentWrapper.addView(headerIconMarkdown);
            applyDefaultStyle(headerIconMarkdown, vMGroupHeader, headerIcon);
        }
    }

    private final void applyDefaultStyle(HeaderIconMarkdown headerIconMarkdown, VMGroupHeader vMGroupHeader, WizardResourceImage wizardResourceImage) {
        int i;
        int i2;
        float f;
        Integer num;
        if (getParent().singleComponentMode()) {
            headerIconMarkdown.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16));
            i = R.dimen.HeaderIconLargeHeight;
            i2 = 1;
            f = 1.0f;
            num = Integer.valueOf(com.moneyfarm.designSystem.R.color.TextLabelLight);
        } else {
            headerIconMarkdown.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12));
            i = R.dimen.HeaderIconMediumHeight;
            i2 = 3;
            f = 0.0f;
            num = null;
        }
        int i3 = i;
        int i4 = i2;
        float f2 = f;
        if (wizardResourceImage.getAnimated()) {
            int resourceId = wizardResourceImage.getResourceId();
            boolean loop = wizardResourceImage.getLoop();
            Integer valueOf = Integer.valueOf(i4);
            LottieAnimationParam[] customAnimation = vMGroupHeader.getCustomAnimation(wizardResourceImage);
            headerIconMarkdown.setAnimation(resourceId, loop, valueOf, 200L, (LottieAnimationParam[]) Arrays.copyOf(customAnimation, customAnimation.length));
        } else {
            headerIconMarkdown.setIcon(wizardResourceImage.getResourceId(), Integer.valueOf(i4));
        }
        headerIconMarkdown.setIconSize(i3, -2);
        headerIconMarkdown.setTitle(vMGroupHeader.getTitle(), i4);
        HeaderIconMarkdown headerIconMarkdown2 = headerIconMarkdown;
        HeaderBaseMarkdown.setSubtitle$default(headerIconMarkdown2, null, 0, 2, null);
        headerIconMarkdown.setMarkdown(vMGroupHeader.getMarkdown(), i4, num);
        setupWeights(f2, headerIconMarkdown2);
    }

    private final void applyPromotionStyle(HeaderPromotion headerPromotion, VMGroupHeader vMGroupHeader, WizardResourceImage wizardResourceImage) {
        HeaderPromotion headerPromotion2;
        int i = R.dimen.HeaderIconLargeHeight;
        if (wizardResourceImage.getAnimated()) {
            int resourceId = wizardResourceImage.getResourceId();
            boolean loop = wizardResourceImage.getLoop();
            LottieAnimationParam[] customAnimation = vMGroupHeader.getCustomAnimation(wizardResourceImage);
            headerPromotion2 = headerPromotion;
            headerPromotion2.setAnimation(resourceId, loop, 3, 200L, (LottieAnimationParam[]) Arrays.copyOf(customAnimation, customAnimation.length));
        } else {
            headerPromotion2 = headerPromotion;
            headerPromotion2.setIcon(wizardResourceImage.getResourceId(), 3);
        }
        headerPromotion2.setIconSize(i, -2);
        headerPromotion2.setTitle(vMGroupHeader.getTitle(), 3);
        HeaderPromotion headerPromotion3 = headerPromotion2;
        HeaderBaseMarkdown.setMarkdown$default(headerPromotion3, vMGroupHeader.getMarkdown(), 3, null, 4, null);
        setupWeights(1.0f, headerPromotion3);
    }

    private final void applyBreadcrumbIntroStyle(HeaderBreadcrumbIntro headerBreadcrumbIntro, VMGroupHeader vMGroupHeader, WizardResourceImage wizardResourceImage) {
        HeaderBreadcrumbIntro headerBreadcrumbIntro2;
        int i = R.dimen.HeaderIconLargeHeight;
        int i2 = com.moneyfarm.designSystem.R.color.TextLabelLight;
        headerBreadcrumbIntro.setStepCounter(vMGroupHeader.stepCounterValue(), 1);
        if (wizardResourceImage.getAnimated()) {
            int resourceId = wizardResourceImage.getResourceId();
            boolean loop = wizardResourceImage.getLoop();
            LottieAnimationParam[] customAnimation = vMGroupHeader.getCustomAnimation(wizardResourceImage);
            headerBreadcrumbIntro2 = headerBreadcrumbIntro;
            headerBreadcrumbIntro2.setAnimation(resourceId, loop, 1, 200L, (LottieAnimationParam[]) Arrays.copyOf(customAnimation, customAnimation.length));
        } else {
            headerBreadcrumbIntro2 = headerBreadcrumbIntro;
            headerBreadcrumbIntro2.setIcon(wizardResourceImage.getResourceId(), 1);
        }
        headerBreadcrumbIntro2.setIconSize(i, -2);
        headerBreadcrumbIntro2.setTitle(vMGroupHeader.getTitle(), 1);
        HeaderBreadcrumbIntro headerBreadcrumbIntro3 = headerBreadcrumbIntro2;
        HeaderBaseMarkdown.setSubtitle$default(headerBreadcrumbIntro3, null, 0, 2, null);
        headerBreadcrumbIntro2.setMarkdown(vMGroupHeader.getMarkdown(), 3, Integer.valueOf(i2));
        setupWeights(1.0f, headerBreadcrumbIntro3);
    }

    private final void setupWeights(float contentWeight, HeaderBaseMarkdown header) {
        ViewGroup.LayoutParams layoutParams = this.binding.contentWrapper.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).weight = contentWeight;
        ViewGroup.LayoutParams layoutParams2 = header.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).weight = contentWeight;
    }
}
