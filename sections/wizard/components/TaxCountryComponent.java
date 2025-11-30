package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.legacy.Nationality;
import com.moneyfarm.data.legacy.TaxCountry;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMTaxCountry;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import defpackage.getReadableAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TaxCountryComponent.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H\u0002J(\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J*\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00072\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010!H\u0002J&\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001c2\u0006\u0010\u0014\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u001cH\u0002J\u0018\u0010%\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00172\u0006\u0010&\u001a\u00020$H\u0002J.\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u001c2\u0006\u0010\u0014\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/wizard/components/TaxCountryComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/core/Datamanager;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mSelectedCountries", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "updateComponent", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMTaxCountry;", "pickCountry", "pickIdentifier", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "items", "", "Lcom/moneyfarm/data/legacy/TaxCountry$Identifier;", "loadCountries", "parent", "onComplete", "Lkotlin/Function0;", "getItems", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "Lcom/moneyfarm/data/legacy/TaxCountry;", "onItemClick", MediaCallbackResultReceiver.KEY_COUNTRY, "getIdentifierItems", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TaxCountryComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private final Datamanager datamanager;
    private final HeaderSimple mHeader;
    private final ArrayList<String> mSelectedCountries;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ TaxCountryComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, Datamanager datamanager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate, datamanager);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TaxCountryComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, Datamanager datamanager) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.datamanager = datamanager;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeader = headerSimple;
        this.mSelectedCountries = new ArrayList<>();
        this.itemView.setId(R.id.wizard_tax_country_component);
        setup(headerSimple);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMTaxCountry) {
            updateComponent((VMTaxCountry) component);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x025f  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateComponent(final VMTaxCountry component) {
        List<TaxCountry> second;
        TaxCountry taxCountry;
        final TaxCountry taxCountry2;
        Object obj;
        final CellFormItemInputText cellFormItemInputText;
        boolean z;
        List<TaxCountry> second2;
        TaxCountry first;
        if (component.getTaxCountries() == null) {
            loadCountries(component, getParent(), new Function0() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updateComponent$lambda$0;
                    updateComponent$lambda$0 = TaxCountryComponent.updateComponent$lambda$0(TaxCountryComponent.this, component);
                    return updateComponent$lambda$0;
                }
            });
            return;
        }
        Map<String, Object> taxCountry3 = component.getTaxCountry();
        if (taxCountry3 == null) {
            Pair<TaxCountry, List<TaxCountry>> taxCountries = component.getTaxCountries();
            TaxCountry first2 = taxCountries != null ? taxCountries.getFirst() : null;
            if (first2 != null) {
                onItemClick(component, first2);
                return;
            }
        }
        Object obj2 = taxCountry3 != null ? taxCountry3.get(ExifInterface.TAG_RW2_ISO) : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        Pair<TaxCountry, List<TaxCountry>> taxCountries2 = component.getTaxCountries();
        if (Intrinsics.areEqual((taxCountries2 == null || (first = taxCountries2.getFirst()) == null) ? null : first.getCode(), str)) {
            Pair<TaxCountry, List<TaxCountry>> taxCountries3 = component.getTaxCountries();
            if (taxCountries3 != null) {
                taxCountry2 = taxCountries3.getFirst();
            }
            taxCountry2 = null;
        } else {
            Pair<TaxCountry, List<TaxCountry>> taxCountries4 = component.getTaxCountries();
            if (taxCountries4 != null && (second = taxCountries4.getSecond()) != null) {
                Iterator it = second.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        taxCountry = 0;
                        break;
                    } else {
                        taxCountry = it.next();
                        if (Intrinsics.areEqual(((TaxCountry) taxCountry).getCode(), str)) {
                            break;
                        }
                    }
                }
                taxCountry2 = taxCountry;
            }
            taxCountry2 = null;
        }
        this.binding.contentWrapper.removeAllViews();
        this.binding.contentWrapper.addView(this.mHeader);
        HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
        component.clearCountries();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context);
        cellFormItemSelectionDetailed.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17963getWizardComponentTaxResidenceTaxResidenceJxLJQgU(), new MfSParam[0]));
        cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TaxCountryComponent.this.pickCountry(component);
            }
        });
        this.binding.contentWrapper.addView(cellFormItemSelectionDetailed);
        if (taxCountry2 == null) {
            cellFormItemSelectionDetailed.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17634getWizardCommonPickerTitleJxLJQgU(), new MfSParam[0]));
            cellFormItemSelectionDetailed.setIcon(0);
            component.setIdentifier(null);
        } else {
            component.addCountry(taxCountry2);
            cellFormItemSelectionDetailed.setText(getReadableAddress.getLabel(taxCountry2));
            Context context2 = cellFormItemSelectionDetailed.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            cellFormItemSelectionDetailed.setIcon(getReadableAddress.getFlag(taxCountry2, context2));
            this.mSelectedCountries.clear();
            ArrayList<String> arrayList = this.mSelectedCountries;
            String code = taxCountry2.getCode();
            if (code == null) {
                code = "";
            }
            arrayList.add(0, code);
            final List<TaxCountry.Identifier> identifiers = taxCountry2.getIdentifiers();
            if (identifiers != null) {
                Iterator it2 = identifiers.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it2.next();
                        if (component.getManager().isTaxCountryIdentifier(taxCountry2.getCode(), ((TaxCountry.Identifier) obj).getType())) {
                            break;
                        }
                    }
                }
                final TaxCountry.Identifier identifier = (TaxCountry.Identifier) obj;
                if (identifier == null) {
                    identifier = (TaxCountry.Identifier) CollectionsKt.firstOrNull((List) identifiers);
                }
                component.setIdentifier(identifier);
                component.getManager().setTaxCountryIdentifier(taxCountry2.getCode(), identifier != null ? identifier.getType() : null);
                if (identifiers.size() > 1) {
                    Context context3 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    CellFormItemSelectionDetailed cellFormItemSelectionDetailed2 = new CellFormItemSelectionDetailed(context3);
                    cellFormItemSelectionDetailed2.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17962getWizardComponentTaxResidenceIdentifierTypeJxLJQgU(), new MfSParam[0]));
                    cellFormItemSelectionDetailed2.setText(identifier != null ? getReadableAddress.getLabel(identifier) : null);
                    CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed2, true, false, false, 6, null);
                    cellFormItemSelectionDetailed2.showChevron(true);
                    cellFormItemSelectionDetailed2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$$ExternalSyntheticLambda4
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TaxCountryComponent.updateComponent$lambda$8$lambda$4(TaxCountryComponent.this, component, taxCountry2, identifiers, view);
                        }
                    });
                    this.binding.contentWrapper.addView(cellFormItemSelectionDetailed2);
                }
                if (identifier != null) {
                    CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed, true, false, false, 6, null);
                    Context context4 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    cellFormItemInputText = new CellFormItemInputText(context4);
                    CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
                    cellFormItemInputText.setLabelText(getReadableAddress.getLabel(identifier));
                    cellFormItemInputText.getInput().setInputType(4096);
                    cellFormItemInputText.setEditorActionNext(null);
                    cellFormItemInputText.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit updateComponent$lambda$8$lambda$6;
                            updateComponent$lambda$8$lambda$6 = TaxCountryComponent.updateComponent$lambda$8$lambda$6(CellFormItemInputText.this, identifier, this, taxCountry2, (Editable) obj3);
                            return updateComponent$lambda$8$lambda$6;
                        }
                    });
                    cellFormItemInputText.setText(component.getManager().getIdentifier(true, taxCountry2.getCode(), identifier.getType()));
                    this.binding.contentWrapper.addView(cellFormItemInputText);
                    getParent().setIdentifierObserver(component.getId(), new Function4() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                            Unit updateComponent$lambda$8$lambda$7;
                            updateComponent$lambda$8$lambda$7 = TaxCountryComponent.updateComponent$lambda$8$lambda$7(CellFormItemInputText.this, taxCountry2, identifier, (EditText) obj3, (String) obj4, (String) obj5, (String) obj6);
                            return updateComponent$lambda$8$lambda$7;
                        }
                    });
                    Pair<TaxCountry, List<TaxCountry>> taxCountries5 = component.getTaxCountries();
                    z = ((taxCountries5 == null ? taxCountries5.getFirst() : null) == null ? 1 : 0) + ((taxCountries5 != null || (second2 = taxCountries5.getSecond()) == null) ? 0 : second2.size()) <= 1;
                    CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) cellFormItemSelectionDetailed.getContent().getContent(), z, false, 4, (Object) null);
                    if (z) {
                        cellFormItemSelectionDetailed.showChevron(true);
                    }
                    if (getParent().singleComponentMode() || cellFormItemInputText == null) {
                    }
                    CellFormItem.showKeyboard$default(cellFormItemInputText, null, 1, null);
                    return;
                }
            }
        }
        cellFormItemInputText = null;
        Pair<TaxCountry, List<TaxCountry>> taxCountries52 = component.getTaxCountries();
        if (((taxCountries52 == null ? taxCountries52.getFirst() : null) == null ? 1 : 0) + ((taxCountries52 != null || (second2 = taxCountries52.getSecond()) == null) ? 0 : second2.size()) <= 1) {
        }
        CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) cellFormItemSelectionDetailed.getContent().getContent(), z, false, 4, (Object) null);
        if (z) {
        }
        if (getParent().singleComponentMode()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$lambda$0(TaxCountryComponent taxCountryComponent, VMTaxCountry vMTaxCountry) {
        taxCountryComponent.updateComponent(vMTaxCountry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateComponent$lambda$8$lambda$4(TaxCountryComponent taxCountryComponent, VMTaxCountry vMTaxCountry, TaxCountry taxCountry, List list, View view) {
        taxCountryComponent.pickIdentifier(vMTaxCountry, taxCountry.getCode(), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$lambda$8$lambda$6(final CellFormItemInputText cellFormItemInputText, TaxCountry.Identifier identifier, TaxCountryComponent taxCountryComponent, TaxCountry taxCountry, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cellFormItemInputText.setError(false);
        identifier.setValue(StringsKt.isBlank(it) ? null : StringsKt.trim((CharSequence) it.toString()).toString());
        taxCountryComponent.getParent().setIdentifierSync(cellFormItemInputText.getInput(), true, taxCountry.getCode(), identifier.getType(), identifier.getValue());
        String value = identifier.getValue();
        if (value != null && value.length() > 0 && !identifier.isValid()) {
            taxCountryComponent.lazyValidation(new Function0() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updateComponent$lambda$8$lambda$6$lambda$5;
                    updateComponent$lambda$8$lambda$6$lambda$5 = TaxCountryComponent.updateComponent$lambda$8$lambda$6$lambda$5(CellFormItemInputText.this);
                    return updateComponent$lambda$8$lambda$6$lambda$5;
                }
            });
        } else {
            AbsComponent.lazyValidation$default(taxCountryComponent, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$lambda$8$lambda$6$lambda$5(CellFormItemInputText cellFormItemInputText) {
        cellFormItemInputText.setError(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$lambda$8$lambda$7(CellFormItemInputText cellFormItemInputText, TaxCountry taxCountry, TaxCountry.Identifier identifier, EditText callerEditText, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callerEditText, "callerEditText");
        if (Intrinsics.areEqual(cellFormItemInputText.getInput(), callerEditText)) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(str, taxCountry.getCode()) && Intrinsics.areEqual(str2, identifier.getType())) {
            if (!Intrinsics.areEqual(str3 == null ? "" : str3, StringsKt.trim((CharSequence) cellFormItemInputText.getText().toString()).toString()) && !Intrinsics.areEqual(str3, Nationality.Identifier.NOT_PROVIDED)) {
                cellFormItemInputText.setText(str3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickCountry(VMTaxCountry component) {
        List<TaxCountry> second;
        List<TaxCountry> mutableList;
        TaxCountry first;
        Pair<TaxCountry, List<TaxCountry>> taxCountries = component.getTaxCountries();
        if (taxCountries == null || (second = taxCountries.getSecond()) == null || (mutableList = CollectionsKt.toMutableList((Collection) second)) == null) {
            return;
        }
        Pair<TaxCountry, List<TaxCountry>> taxCountries2 = component.getTaxCountries();
        if (taxCountries2 != null && (first = taxCountries2.getFirst()) != null) {
            mutableList.add(first);
        }
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$pickCountry$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((TaxCountry) t).getNormalizedLowercaseLabel(), ((TaxCountry) t2).getNormalizedLowercaseLabel());
                }
            });
        }
        new BottomSheetSearchDialog().show(getParent().getPageFragmentManager(), getParent().getPageFragmentVew(), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17633getWizardCommonPickerSearchHintJxLJQgU(), new MfSParam[0]), getItems(component, mutableList), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$pickCountry$2
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
            public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(item, "item");
                dialog.dismiss();
            }
        }, (r17 & 64) != 0 ? null : null);
    }

    private final void pickIdentifier(VMTaxCountry component, String countryCode, List<TaxCountry.Identifier> items) {
        new BottomSheetSearchDialog().show(getParent().getPageFragmentManager(), getParent().getPageFragmentVew(), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17633getWizardCommonPickerSearchHintJxLJQgU(), new MfSParam[0]), getIdentifierItems(component, countryCode, items), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$pickIdentifier$1
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
            public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(item, "item");
                dialog.dismiss();
            }
        }, (r17 & 64) != 0 ? null : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loadCountries$default(TaxCountryComponent taxCountryComponent, VMTaxCountry vMTaxCountry, MultiComponentPageDelegate multiComponentPageDelegate, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        taxCountryComponent.loadCountries(vMTaxCountry, multiComponentPageDelegate, function0);
    }

    private final void loadCountries(final VMTaxCountry component, final MultiComponentPageDelegate parent, final Function0<Unit> onComplete) {
        parent.setLoading(true);
        this.datamanager.getTaxResidencies(parent.getPageActivity(), new MfClientManager.MFCallback<Pair<? extends TaxCountry, ? extends List<? extends TaxCountry>>>() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$loadCountries$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public /* bridge */ /* synthetic */ void onResponse(Pair<? extends TaxCountry, ? extends List<? extends TaxCountry>> pair) {
                onResponse2((Pair<TaxCountry, ? extends List<TaxCountry>>) pair);
            }

            /* renamed from: onResponse, reason: avoid collision after fix types in other method */
            public void onResponse2(Pair<TaxCountry, ? extends List<TaxCountry>> response) {
                MultiComponentPageDelegate.this.setLoading(false);
                component.setTaxCountries(response);
                if (response == null) {
                    MfAlertUtils.INSTANCE.showError(MultiComponentPageDelegate.this.getPageActivity(), MfErrorEntity.EmptyError.INSTANCE);
                    return;
                }
                Function0<Unit> function0 = onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                MultiComponentPageDelegate.this.setLoading(false);
                Function0<Unit> function0 = onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }

    private final List<FormCellSelectionDetailed> getItems(VMTaxCountry component, List<TaxCountry> items) {
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            for (TaxCountry taxCountry : items) {
                String label = getReadableAddress.getLabel(taxCountry);
                if (label != null && label.length() != 0) {
                    arrayList.add(new TaxCountryComponent$getItems$1$1(taxCountry, this, component));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemClick(final VMTaxCountry component, TaxCountry country) {
        component.setTaxCountry(country);
        this.itemView.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.TaxCountryComponent$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TaxCountryComponent.this.updateComponent(component);
            }
        });
    }

    private final List<FormCellSelectionDetailed> getIdentifierItems(VMTaxCountry component, String countryCode, List<TaxCountry.Identifier> items) {
        ArrayList arrayList = new ArrayList();
        for (TaxCountry.Identifier identifier : items) {
            if (getReadableAddress.getLabel(identifier).length() != 0) {
                arrayList.add(new TaxCountryComponent$getIdentifierItems$1$1(identifier, component, countryCode, this));
            }
        }
        return arrayList;
    }
}
