package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.ThemeDetailsActivity;
import com.moneyfarm.sections.thematics.models.UITheme;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMThemesSelect;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.SelectionOption;
import com.moneyfarm.ui.TagView;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemesSelectComponent.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u001a\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\f\u0010\u001d\u001a\u00020\u0011*\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/ThemesSelectComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "themesSelectViewModel", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMThemesSelect;", "getThemesSelectViewModel", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMThemesSelect;", "mHeader", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "loadUI", "onActivityResult", "resultCode", "", "data", "Landroid/content/Intent;", "addCell", "theme", "Lcom/moneyfarm/sections/thematics/models/UITheme;", "addDivider", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemesSelectComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private final HeaderSimpleMarkdown mHeader;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ ThemesSelectComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public ThemesSelectComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimpleMarkdown headerSimpleMarkdown = new HeaderSimpleMarkdown(context, null, 0, 6, null);
        this.mHeader = headerSimpleMarkdown;
        this.itemView.setId(R.id.wizard_themes_select_component);
        setup(headerSimpleMarkdown);
        binding.contentWrapper.setPadding(0, 0, 0, this.itemView.getResources().getDimensionPixelSize(R.dimen.CommonMargin8));
        LinearLayout contentWrapper = binding.contentWrapper;
        Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
        addDivider(contentWrapper);
    }

    private final VMThemesSelect getThemesSelectViewModel() {
        VMComponent mComponent = getMComponent();
        VMThemesSelect vMThemesSelect = mComponent instanceof VMThemesSelect ? (VMThemesSelect) mComponent : null;
        if (vMThemesSelect != null) {
            return vMThemesSelect;
        }
        throw new IllegalArgumentException("Don't call themesSelectViewModel before the setupComponent()".toString());
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMThemesSelect) {
            HeaderBaseMarkdown.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            loadUI();
        }
    }

    private final void loadUI() {
        this.binding.contentWrapper.removeAllViews();
        this.binding.contentWrapper.addView(this.mHeader);
        Iterator<T> it = getThemesSelectViewModel().getThemes().iterator();
        while (it.hasNext()) {
            addCell((UITheme) it.next());
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onActivityResult(int resultCode, Intent data) {
        ArrayList<String> stringArrayListExtra;
        if (resultCode == -1) {
            getThemesSelectViewModel().setThemesListAsSelected((data == null || (stringArrayListExtra = data.getStringArrayListExtra(ThemeDetailsActivity.SELECTED_THEMES)) == null) ? CollectionsKt.emptyList() : stringArrayListExtra);
            loadUI();
        }
    }

    private final void addCell(final UITheme theme) {
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final SelectionOption selectionOption = new SelectionOption(context, null, 0, 6, null);
        selectionOption.setupComponent(theme.getTitle(), (r15 & 2) != 0 ? SelectionOption.CheckboxState.UNCHECKED : getThemesSelectViewModel().isThemeSelected(theme.getId()) ? SelectionOption.CheckboxState.CHECKED : SelectionOption.CheckboxState.UNCHECKED, (r15 & 4) != 0 ? null : null, (r15 & 8) != 0 ? null : theme.getIsESG() ? new SelectionOption.Badge(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE) : null, (r15 & 16) != 0 ? null : Integer.valueOf(theme.getIllustration()), (r15 & 32) != 0 ? null : new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.ThemesSelectComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThemesSelectComponent.addCell$lambda$3$lambda$1(ThemesSelectComponent.this, theme, selectionOption, view);
            }
        }, (r15 & 64) != 0 ? null : new SelectionOption.Action(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17357getThematicsActionsLearnMoreJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.ThemesSelectComponent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThemesSelectComponent.addCell$lambda$3$lambda$2(ThemesSelectComponent.this, theme, view);
            }
        }));
        selectionOption.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        SelectionOption selectionOption2 = selectionOption;
        isNotAttached.setupMargins$default(selectionOption2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        this.binding.contentWrapper.addView(selectionOption2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCell$lambda$3$lambda$1(ThemesSelectComponent themesSelectComponent, UITheme uITheme, SelectionOption selectionOption, View view) {
        themesSelectComponent.getThemesSelectViewModel().setThemeSelection(uITheme.getId(), selectionOption.getCheckboxState() == SelectionOption.CheckboxState.CHECKED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCell$lambda$3$lambda$2(ThemesSelectComponent themesSelectComponent, UITheme uITheme, View view) {
        ThemeDetailsActivity.INSTANCE.launchForResult(themesSelectComponent.itemView.getContext(), themesSelectComponent.getParent().getActivityResultLauncher(), new ArrayList<>(themesSelectComponent.getThemesSelectViewModel().getAvailableThemes()), themesSelectComponent.getThemesSelectViewModel().getSelectedThemes(), uITheme.getId());
    }

    private final void addDivider(LinearLayout linearLayout) {
        linearLayout.setDividerDrawable(ContextCompat.getDrawable(linearLayout.getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_16dp));
        linearLayout.setShowDividers(2);
    }
}
