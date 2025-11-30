package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.components.SingleSelectComponent;
import com.moneyfarm.ui.ScreenFormPageRecycler;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleSelectComponent.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\n"}, d2 = {"com/moneyfarm/sections/wizard/components/SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$setupItems$1$1", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "getText", "", "showRadioButton", "", "checked", "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$setupItems$1$1 implements FormCellSelectionDetailed {
    final /* synthetic */ Map<String, Object> $answer;
    final /* synthetic */ Object $answerId;
    final /* synthetic */ ScreenFormPageRecycler $recyclerPage;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showRadioButton() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$setupItems$1$1(Map<String, ? extends Object> map, Object obj, ScreenFormPageRecycler screenFormPageRecycler) {
        this.$answer = map;
        this.$answerId = obj;
        this.$recyclerPage = screenFormPageRecycler;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: enabled */
    public boolean get$enabled() {
        return super.get$enabled();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getBadge() {
        return super.getBadge();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getFooter() {
        return super.getFooter();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: getHeader */
    public CharSequence get$header() {
        return super.get$header();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getIcon */
    public int get$icon() {
        return super.get$icon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public SelectionBaseView.Style getSelectionViewStyle() {
        return super.getSelectionViewStyle();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed, com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getType */
    public CellSelectionType mo20870getType() {
        return super.mo20870getType();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public Function0<Unit> onClick() {
        final Object obj = this.$answerId;
        final ScreenFormPageRecycler screenFormPageRecycler = this.$recyclerPage;
        return new Function0() { // from class: com.moneyfarm.sections.wizard.components.SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$setupItems$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$0;
                onClick$lambda$0 = SingleSelectComponent$SingleSelectComponentPickerActivity$SingleSelectComponentPickerFragment$setupItems$1$1.onClick$lambda$0(obj, screenFormPageRecycler);
                return onClick$lambda$0;
            }
        };
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public CharSequence[] searchIn() {
        return super.searchIn();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showCheckbox() {
        return super.showCheckbox();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronDown() {
        return super.showChevronDown();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronRight() {
        return super.showChevronRight();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public IconInterface stateIcon() {
        return super.stateIcon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: getText */
    public CharSequence get$text() {
        MfS.Companion companion = MfS.INSTANCE;
        Object obj = this.$answer.get("title");
        return companion.smithers(obj instanceof String ? (String) obj : null, new MfSParam[0]);
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: checked */
    public boolean getAccepted() {
        return Intrinsics.areEqual(SingleSelectComponent.SingleSelectComponentPickerActivity.INSTANCE.getSSelectedAnswer$app_playStoreRelease(), this.$answerId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$0(Object obj, ScreenFormPageRecycler screenFormPageRecycler) {
        SingleSelectComponent.SingleSelectComponentPickerActivity.INSTANCE.setSSelectedAnswer$app_playStoreRelease(obj);
        screenFormPageRecycler.notifyDataSetChanged();
        return Unit.INSTANCE;
    }
}
