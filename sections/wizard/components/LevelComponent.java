package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.databinding.WizardLevelComponentBinding;
import com.moneyfarm.databinding.WizardLevelComponentEntryBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMLevel;
import com.moneyfarm.ui.HeaderSection;
import io.sentry.protocol.Request;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LevelComponent.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/LevelComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSection;", "mLevel", "mLabelMin", "Landroid/widget/TextView;", "mLabelMax", "mCells", "", "", "Lcom/moneyfarm/sections/wizard/components/LevelComponent$EntryCell;", "mBGSelectedRes", "mBGUnselectedRes", "mTextSelectedRes", "mTextUnselectedRes", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "EntryCell", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class LevelComponent extends AbsComponent {
    public static final int $stable = 8;
    private final int mBGSelectedRes;
    private final int mBGUnselectedRes;
    private final Map<Integer, EntryCell> mCells;
    private final HeaderSection mHeader;
    private final TextView mLabelMax;
    private final TextView mLabelMin;
    private final ViewGroup mLevel;
    private final int mTextSelectedRes;
    private final int mTextUnselectedRes;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ LevelComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public LevelComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r9, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.itemView.setId(R.id.wizard_level_component);
        binding.contentWrapper.setPadding(0, 0, 0, binding.getRoot().getResources().getDimensionPixelSize(R.dimen.CommonMargin8));
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSection headerSection = new HeaderSection(context);
        this.mHeader = headerSection;
        HeaderSection.setPaddingRes$default(headerSection, null, Integer.valueOf(R.dimen.CommonMargin4), null, Integer.valueOf(R.dimen.CommonMargin0), 5, null);
        binding.contentWrapper.addView(headerSection);
        WizardLevelComponentBinding inflate = WizardLevelComponentBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()), binding.contentWrapper, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        binding.contentWrapper.addView(inflate.getRoot());
        LinearLayout level = inflate.level;
        Intrinsics.checkNotNullExpressionValue(level, "level");
        this.mLevel = level;
        TextView levelLabelMin = inflate.levelLabelMin;
        Intrinsics.checkNotNullExpressionValue(levelLabelMin, "levelLabelMin");
        this.mLabelMin = levelLabelMin;
        TextView levelLabelMax = inflate.levelLabelMax;
        Intrinsics.checkNotNullExpressionValue(levelLabelMax, "levelLabelMax");
        this.mLabelMax = levelLabelMax;
        this.mCells = new LinkedHashMap();
        this.mBGSelectedRes = com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular;
        this.mBGUnselectedRes = com.moneyfarm.designSystem.R.color.SpaceSurfaceRegular;
        this.mTextSelectedRes = com.moneyfarm.designSystem.R.color.AccentOnTokenSecondaryRegular;
        this.mTextUnselectedRes = com.moneyfarm.designSystem.R.color.TextLabelRegular;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LevelComponent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/LevelComponent$EntryCell;", "", "entryView", "Landroid/view/View;", "label", "Landroid/widget/TextView;", "<init>", "(Landroid/view/View;Landroid/widget/TextView;)V", "getEntryView", "()Landroid/view/View;", "getLabel", "()Landroid/widget/TextView;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class EntryCell {
        private final View entryView;
        private final TextView label;

        public static /* synthetic */ EntryCell copy$default(EntryCell entryCell, View view, TextView textView, int i, Object obj) {
            if ((i & 1) != 0) {
                view = entryCell.entryView;
            }
            if ((i & 2) != 0) {
                textView = entryCell.label;
            }
            return entryCell.copy(view, textView);
        }

        /* renamed from: component1, reason: from getter */
        public final View getEntryView() {
            return this.entryView;
        }

        /* renamed from: component2, reason: from getter */
        public final TextView getLabel() {
            return this.label;
        }

        public final EntryCell copy(View entryView, TextView label) {
            Intrinsics.checkNotNullParameter(entryView, "entryView");
            Intrinsics.checkNotNullParameter(label, "label");
            return new EntryCell(entryView, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntryCell)) {
                return false;
            }
            EntryCell entryCell = (EntryCell) other;
            return Intrinsics.areEqual(this.entryView, entryCell.entryView) && Intrinsics.areEqual(this.label, entryCell.label);
        }

        public int hashCode() {
            return (this.entryView.hashCode() * 31) + this.label.hashCode();
        }

        public String toString() {
            return "EntryCell(entryView=" + this.entryView + ", label=" + this.label + ")";
        }

        public EntryCell(View entryView, TextView label) {
            Intrinsics.checkNotNullParameter(entryView, "entryView");
            Intrinsics.checkNotNullParameter(label, "label");
            this.entryView = entryView;
            this.label = label;
        }

        public final View getEntryView() {
            return this.entryView;
        }

        public final TextView getLabel() {
            return this.label;
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (!(component instanceof VMLevel)) {
            return;
        }
        Object param = component.getParam("minLevel");
        Long l = param instanceof Long ? (Long) param : null;
        if (l == null) {
            return;
        }
        final int longValue = (int) l.longValue();
        Object param2 = component.getParam("maxLevel");
        Long l2 = param2 instanceof Long ? (Long) param2 : null;
        if (l2 == null) {
            return;
        }
        int longValue2 = (int) l2.longValue();
        Object param3 = component.getParam("minTitle");
        String str = param3 instanceof String ? (String) param3 : null;
        if (str == null) {
            return;
        }
        Object param4 = component.getParam("maxTitle");
        String str2 = param4 instanceof String ? (String) param4 : null;
        if (str2 == null) {
            return;
        }
        this.mLevel.removeAllViews();
        this.mHeader.setTitle(component.getTitle());
        this.mLabelMin.setText(MfS.INSTANCE.smithers(str, new MfSParam[0]));
        this.mLabelMax.setText(MfS.INSTANCE.smithers(str2, new MfSParam[0]));
        Integer value = ((VMLevel) component).getValue();
        if (longValue > longValue2) {
            return;
        }
        while (true) {
            final EntryCell entryCell = this.mCells.get(Integer.valueOf(longValue));
            if (entryCell == null) {
                WizardLevelComponentEntryBinding inflate = WizardLevelComponentEntryBinding.inflate(LayoutInflater.from(this.itemView.getContext()), this.mLevel, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                Map<Integer, EntryCell> map = this.mCells;
                Integer valueOf = Integer.valueOf(longValue);
                RelativeLayout root = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                TextView levelEntryLabel = inflate.levelEntryLabel;
                Intrinsics.checkNotNullExpressionValue(levelEntryLabel, "levelEntryLabel");
                map.put(valueOf, new EntryCell(root, levelEntryLabel));
                EntryCell entryCell2 = this.mCells.get(Integer.valueOf(longValue));
                Intrinsics.checkNotNull(entryCell2);
                entryCell = entryCell2;
            }
            this.mLevel.addView(entryCell.getEntryView());
            entryCell.getLabel().setText(String.valueOf(longValue));
            setupComponent$setupCell(this, entryCell, value != null && value.intValue() == longValue);
            entryCell.getEntryView().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.LevelComponent$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LevelComponent.setupComponent$lambda$2(LevelComponent.this, component, longValue, entryCell, view);
                }
            });
            if (longValue == longValue2) {
                return;
            } else {
                longValue++;
            }
        }
    }

    private static final void setupComponent$setupCell(LevelComponent levelComponent, EntryCell entryCell, boolean z) {
        if (z) {
            entryCell.getEntryView().setBackgroundResource(levelComponent.mBGSelectedRes);
            DSExtensionsKt.setTextColorRes(entryCell.getLabel(), levelComponent.mTextSelectedRes);
        } else {
            entryCell.getEntryView().setBackgroundResource(levelComponent.mBGUnselectedRes);
            DSExtensionsKt.setTextColorRes(entryCell.getLabel(), levelComponent.mTextUnselectedRes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$2(LevelComponent levelComponent, VMComponent vMComponent, int i, EntryCell entryCell, View view) {
        for (EntryCell entryCell2 : levelComponent.mCells.values()) {
            setupComponent$setupCell(levelComponent, entryCell2, Intrinsics.areEqual(entryCell2, entryCell));
        }
        ((VMLevel) vMComponent).setValue(i);
    }
}
