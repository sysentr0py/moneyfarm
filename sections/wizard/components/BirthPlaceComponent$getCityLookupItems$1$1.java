package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.CityLookup;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.wizard.viewmodels.components.VMBirthPlace;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BirthPlaceComponent.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\n"}, d2 = {"com/moneyfarm/sections/wizard/components/BirthPlaceComponent$getCityLookupItems$1$1", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "getText", "", "getFooter", "showChevronRight", "", "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BirthPlaceComponent$getCityLookupItems$1$1 implements FormCellSelectionDetailed {
    final /* synthetic */ VMBirthPlace $component;
    final /* synthetic */ CityLookup $it;
    final /* synthetic */ BirthPlaceComponent this$0;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronRight() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BirthPlaceComponent$getCityLookupItems$1$1(CityLookup cityLookup, VMBirthPlace vMBirthPlace, BirthPlaceComponent birthPlaceComponent) {
        this.$it = cityLookup;
        this.$component = vMBirthPlace;
        this.this$0 = birthPlaceComponent;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: checked */
    public boolean getAccepted() {
        return super.getAccepted();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean enabled() {
        return super.enabled();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getBadge() {
        return super.getBadge();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getHeader() {
        return super.getHeader();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public int getIcon() {
        return super.getIcon();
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
        final VMBirthPlace vMBirthPlace = this.$component;
        final CityLookup cityLookup = this.$it;
        final BirthPlaceComponent birthPlaceComponent = this.this$0;
        return new Function0() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$getCityLookupItems$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$0;
                onClick$lambda$0 = BirthPlaceComponent$getCityLookupItems$1$1.onClick$lambda$0(VMBirthPlace.this, cityLookup, birthPlaceComponent);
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
    public boolean showRadioButton() {
        return super.showRadioButton();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public IconInterface stateIcon() {
        return super.stateIcon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getText() {
        return this.$it.getCity();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getFooter() {
        return this.$it.getProvince();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$0(VMBirthPlace vMBirthPlace, CityLookup cityLookup, BirthPlaceComponent birthPlaceComponent) {
        vMBirthPlace.setBirthPlace(cityLookup.getCity(), vMBirthPlace.getBirthCountry(), cityLookup.getProvince());
        birthPlaceComponent.updateComponent(vMBirthPlace);
        return Unit.INSTANCE;
    }
}
