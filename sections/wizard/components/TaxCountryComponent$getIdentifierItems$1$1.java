package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.TaxCountry;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import defpackage.getReadableAddress;
import defpackage.read;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaxCountryComponent.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0015\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/moneyfarm/sections/wizard/components/TaxCountryComponent$getIdentifierItems$1$1", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "getText", "", "onClick", "Lkotlin/Function0;", "", "searchIn", "", "()[Ljava/lang/CharSequence;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TaxCountryComponent$getIdentifierItems$1$1 implements FormCellSelectionDetailed {
    final /* synthetic */ VMTaxCountry $component;
    final /* synthetic */ String $countryCode;
    final /* synthetic */ TaxCountry.Identifier $it;
    final /* synthetic */ TaxCountryComponent this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TaxCountryComponent$getIdentifierItems$1$1(TaxCountry.Identifier identifier, VMTaxCountry vMTaxCountry, String str, TaxCountryComponent taxCountryComponent) {
        this.$it = identifier;
        this.$component = vMTaxCountry;
        this.$countryCode = str;
        this.this$0 = taxCountryComponent;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: checked */
    public boolean getAccepted() {
        return super.getAccepted();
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
        final VMTaxCountry vMTaxCountry = this.$component;
        final String str = this.$countryCode;
        final TaxCountry.Identifier identifier = this.$it;
        final TaxCountryComponent taxCountryComponent = this.this$0;
        return new Function0() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$getIdentifierItems$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$1;
                onClick$lambda$1 = TaxCountryComponent$getIdentifierItems$1$1.onClick$lambda$1(VMTaxCountry.this, str, identifier, taxCountryComponent);
                return onClick$lambda$1;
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
    public boolean showChevronRight() {
        return super.showChevronRight();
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
        return getReadableAddress.getLabel(this.$it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$1(final VMTaxCountry vMTaxCountry, String str, TaxCountry.Identifier identifier, final TaxCountryComponent taxCountryComponent) {
        vMTaxCountry.getManager().setTaxCountryIdentifier(str, identifier.getType());
        taxCountryComponent.itemView.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$getIdentifierItems$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TaxCountryComponent.access$updateComponent(TaxCountryComponent.this, vMTaxCountry);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public CharSequence[] searchIn() {
        String lowerCase = getReadableAddress.getLabel(this.$it).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new CharSequence[]{read.normalize(lowerCase)};
    }
}
