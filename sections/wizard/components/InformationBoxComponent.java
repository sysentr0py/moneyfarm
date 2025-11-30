package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.dialogs.BottomSheetFullscreenDialog;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMInformationBox;
import com.moneyfarm.sections.wizard.viewmodels.components.shared.InfoBoxSection;
import com.moneyfarm.sections.wizard.viewmodels.components.shared.TypedItem;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.DividerView;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.SelectionDetailedViewContent;
import com.moneyfarm.ui.common.ContentCard;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: InformationBoxComponent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/InformationBoxComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "getSectionViews", "", "Landroid/view/View;", "sections", "Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/InfoBoxSection;", "headerTitle", "", "viewsForModal", "", "BottomSheetContentInfo", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InformationBoxComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ InformationBoxComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public InformationBoxComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.itemView.setId(R.id.wizard_infobox_component);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMInformationBox) {
            VMInformationBox vMInformationBox = (VMInformationBox) component;
            if (vMInformationBox.getIsCollapsable()) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(context);
                CellSelectionDetailed.setHeader$default(cellSelectionDetailed, component.getTitle(), false, 2, null);
                cellSelectionDetailed.showChevron(true);
                cellSelectionDetailed.setId(R.id.wizard_infobox_component_collapsed_button);
                cellSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.InformationBoxComponent$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        InformationBoxComponent.setupComponent$lambda$2(InformationBoxComponent.this, component, view);
                    }
                });
                this.binding.contentWrapper.addView(cellSelectionDetailed);
                return;
            }
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ContentCard contentCard = new ContentCard(context2);
            this.binding.contentWrapper.addView(contentCard);
            List<View> sectionViews = getSectionViews(vMInformationBox.getSections(), component.getTitle(), false);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sectionViews, 10));
            Iterator<T> it = sectionViews.iterator();
            while (it.hasNext()) {
                contentCard.addContent((View) it.next());
                arrayList.add(Unit.INSTANCE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$2(InformationBoxComponent informationBoxComponent, VMComponent vMComponent, View view) {
        Context context = informationBoxComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContentInfo bottomSheetContentInfo = new BottomSheetContentInfo(context);
        List<View> sectionViews = informationBoxComponent.getSectionViews(((VMInformationBox) vMComponent).getSections(), vMComponent.getTitle(), true);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sectionViews, 10));
        Iterator<T> it = sectionViews.iterator();
        while (it.hasNext()) {
            bottomSheetContentInfo.addView((View) it.next());
            arrayList.add(Unit.INSTANCE);
        }
        Context context2 = informationBoxComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ButtonSimple buttonSimple = new ButtonSimple(context2, null, 0, 6, null);
        buttonSimple.setId(R.id.wizard_infobox_component_model_close);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17700getWizardComponentInformationBoxModalCloseJxLJQgU(), new MfSParam[0]), false, 2, null);
        ButtonSimple.setMarginRes$default(buttonSimple, null, Integer.valueOf(R.dimen.CommonMargin24), null, null, 12, null);
        bottomSheetContentInfo.addView(buttonSimple);
        final BottomSheetFullscreenDialog customView$default = BottomSheetFullscreenDialog.setCustomView$default(new BottomSheetFullscreenDialog().show(informationBoxComponent.getParent().getPageFragmentManager(), informationBoxComponent.getParent().getPageFragmentVew()), bottomSheetContentInfo, false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.InformationBoxComponent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetFullscreenDialog.this.dismiss();
            }
        });
    }

    private final List<View> getSectionViews(List<InfoBoxSection> sections, String headerTitle, boolean viewsForModal) {
        ArrayList arrayList = new ArrayList();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSection headerSection = new HeaderSection(context);
        if (viewsForModal) {
            headerSection.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin8));
        } else {
            headerSection.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0));
        }
        headerSection.setTitle(headerTitle);
        arrayList.add(headerSection);
        int i = 0;
        for (Object obj : sections) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            for (InfoBoxSection.Content content : ((InfoBoxSection) obj).getContents()) {
                StringBuilder sb = new StringBuilder();
                for (TypedItem typedItem : content.getItems()) {
                    String value = typedItem.getValue();
                    if (value != null && value.length() > 0) {
                        if (sb.length() > 0) {
                            sb.append(StringUtils.LF);
                        }
                        sb.append(typedItem.getValue());
                    }
                }
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                SelectionDetailedViewContent createDetailContentRow = createDetailContentRow(context2, content.getTitle(), sb2);
                createDetailContentRow.setId(R.id.wizard_infobox_component_content_item);
                createDetailContentRow.getTextView().setTextIsSelectable(true);
                arrayList.add(createDetailContentRow);
            }
            if (i2 != sections.size()) {
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                arrayList.add(new DividerView(context3));
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InformationBoxComponent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/InformationBoxComponent$BottomSheetContentInfo;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class BottomSheetContentInfo extends LinearLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BottomSheetContentInfo(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            setOrientation(1);
            setPadding(getResources().getDimensionPixelSize(R.dimen.CommonMargin16), getResources().getDimensionPixelSize(R.dimen.CommonMargin24), getResources().getDimensionPixelSize(R.dimen.CommonMargin16), getResources().getDimensionPixelSize(R.dimen.CommonMargin24));
            setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            setDividerDrawable(ContextCompat.getDrawable(getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_16dp));
            setShowDividers(2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BottomSheetContentInfo(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Intrinsics.checkNotNullParameter(context, "context");
            setOrientation(1);
            setPadding(getResources().getDimensionPixelSize(R.dimen.CommonMargin16), getResources().getDimensionPixelSize(R.dimen.CommonMargin24), getResources().getDimensionPixelSize(R.dimen.CommonMargin16), getResources().getDimensionPixelSize(R.dimen.CommonMargin24));
            setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            setDividerDrawable(ContextCompat.getDrawable(getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_16dp));
            setShowDividers(2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BottomSheetContentInfo(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "context");
            setOrientation(1);
            setPadding(getResources().getDimensionPixelSize(R.dimen.CommonMargin16), getResources().getDimensionPixelSize(R.dimen.CommonMargin24), getResources().getDimensionPixelSize(R.dimen.CommonMargin16), getResources().getDimensionPixelSize(R.dimen.CommonMargin24));
            setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            setDividerDrawable(ContextCompat.getDrawable(getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_16dp));
            setShowDividers(2);
        }
    }
}
