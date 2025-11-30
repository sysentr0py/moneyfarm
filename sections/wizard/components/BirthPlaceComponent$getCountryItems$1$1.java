package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.wizard.viewmodels.components.VMBirthPlace;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.rudderstack.android.sdk.core.ReportManager;
import defpackage.getReadableAddress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BirthPlaceComponent.kt */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\rH\u0016¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"com/moneyfarm/sections/wizard/components/BirthPlaceComponent$getCountryItems$1$1", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "getText", "", "getIcon", "", "showChevronRight", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "onClick", "Lkotlin/Function0;", "", "searchIn", "", "()[Ljava/lang/CharSequence;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BirthPlaceComponent$getCountryItems$1$1 implements FormCellSelectionDetailed {
    final /* synthetic */ VMBirthPlace $component;
    final /* synthetic */ Country $it;
    final /* synthetic */ BirthPlaceComponent this$0;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronRight() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BirthPlaceComponent$getCountryItems$1$1(Country country, BirthPlaceComponent birthPlaceComponent, VMBirthPlace vMBirthPlace) {
        this.$it = country;
        this.this$0 = birthPlaceComponent;
        this.$component = vMBirthPlace;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: checked */
    public boolean getAccepted() {
        return super.getAccepted();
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
        final Country country = this.$it;
        final BirthPlaceComponent birthPlaceComponent = this.this$0;
        return new Function0() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$getCountryItems$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$0;
                onClick$lambda$0 = BirthPlaceComponent$getCountryItems$1$1.onClick$lambda$0(VMBirthPlace.this, country, birthPlaceComponent);
                return onClick$lambda$0;
            }
        };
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
    /* renamed from: getText */
    public CharSequence get$text() {
        return this.$it.getName();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getIcon */
    public int get$icon() {
        Country country = this.$it;
        Context context = this.this$0.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return getReadableAddress.getFlag(country, context);
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: enabled */
    public boolean get$enabled() {
        return !Intrinsics.areEqual(this.$component.getBirthCountry(), this.$it.getCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$0(VMBirthPlace vMBirthPlace, Country country, BirthPlaceComponent birthPlaceComponent) {
        vMBirthPlace.setBirthPlace("", country.getCode(), "");
        birthPlaceComponent.updateComponent(vMBirthPlace);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public CharSequence[] searchIn() {
        return new CharSequence[]{this.$it.getNormalizedLowercaseName()};
    }
}
