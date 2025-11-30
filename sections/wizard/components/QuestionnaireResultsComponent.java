package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMQuestionnaireResults;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireResultsComponent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/QuestionnaireResultsComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mCellLowerResult", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "mCellMiddleResult", "mCellHigherResult", "mFooter", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class QuestionnaireResultsComponent extends AbsComponent {
    public static final int $stable = 8;
    private final CellSelectionDetailed mCellHigherResult;
    private final CellSelectionDetailed mCellLowerResult;
    private final CellSelectionDetailed mCellMiddleResult;
    private final HeaderSimple mFooter;
    private final HeaderSimple mHeader;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ QuestionnaireResultsComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public QuestionnaireResultsComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r13, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeader = headerSimple;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(context2);
        this.mCellLowerResult = cellSelectionDetailed;
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        CellSelectionDetailed cellSelectionDetailed2 = new CellSelectionDetailed(context3);
        this.mCellMiddleResult = cellSelectionDetailed2;
        Context context4 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        CellSelectionDetailed cellSelectionDetailed3 = new CellSelectionDetailed(context4);
        this.mCellHigherResult = cellSelectionDetailed3;
        Context context5 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        HeaderSimple headerSimple2 = new HeaderSimple(context5, null, 0, 6, null);
        this.mFooter = headerSimple2;
        this.itemView.setId(R.id.wizard_questionnaire_results_component);
        setup(headerSimple);
        isNotAttached.setupPadding$default(headerSimple, null, null, null, Integer.valueOf(R.dimen.CommonMargin8), 7, null);
        headerSimple.setCaptionColorRes(com.moneyfarm.designSystem.R.color.TextLabelRegular);
        binding.contentWrapper.addView(headerSimple);
        binding.contentWrapper.addView(cellSelectionDetailed);
        binding.contentWrapper.addView(cellSelectionDetailed2);
        binding.contentWrapper.addView(cellSelectionDetailed3);
        setup(headerSimple2);
        isNotAttached.setupPadding$default(headerSimple2, null, Integer.valueOf(R.dimen.CommonMargin16), null, null, 13, null);
        headerSimple2.setCaptionColorRes(com.moneyfarm.designSystem.R.color.TextLabelRegular);
        binding.contentWrapper.addView(headerSimple2);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMQuestionnaireResults) {
            HeaderSimple.setTitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            HeaderSimple headerSimple = this.mHeader;
            StringBuilder sb = new StringBuilder();
            sb.append(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14901x29856f1f(), new MfSParam[0]));
            sb.append("\n\n");
            sb.append(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14902xbdc9de20(), new MfSParam[0]));
            HeaderSimple.setCaption$default(headerSimple, sb, 0, 2, null);
            CellSelectionDetailed.setHeader$default(this.mCellLowerResult, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14905x41448e9a(), new MfSParam[0]), false, 2, null);
            this.mCellLowerResult.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14906xd588fd9b(), new MfSParam[0]));
            CellSelectionDetailed.setHeader$default(this.mCellMiddleResult, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14907x2fc7951b(), new MfSParam[0]), false, 2, null);
            this.mCellMiddleResult.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14908xc40c041c(), new MfSParam[0]));
            CellSelectionDetailed.setHeader$default(this.mCellHigherResult, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14909x1e4a9b9c(), new MfSParam[0]), false, 2, null);
            this.mCellHigherResult.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14910xb28f0a9d(), new MfSParam[0]));
            HeaderSimple headerSimple2 = this.mFooter;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14903x520e4d21(), new MfSParam[0]));
            sb2.append("\n\n");
            sb2.append(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14904xe652bc22(), new MfSParam[0]));
            HeaderSimple.setCaption$default(headerSimple2, sb2, 0, 2, null);
            int answersResult = ((VMQuestionnaireResults) component).answersResult();
            if (answersResult >= 0 && answersResult < 5) {
                this.mCellMiddleResult.setSelected(false);
                this.mCellHigherResult.setSelected(false);
                this.mCellLowerResult.setSelected(true);
            } else if (5 <= answersResult && answersResult < 8) {
                this.mCellLowerResult.setSelected(false);
                this.mCellHigherResult.setSelected(false);
                this.mCellMiddleResult.setSelected(true);
            } else {
                if (8 > answersResult || answersResult >= 13) {
                    return;
                }
                this.mCellLowerResult.setSelected(false);
                this.mCellMiddleResult.setSelected(false);
                this.mCellHigherResult.setSelected(true);
            }
        }
    }
}
