package com.moneyfarm.sections.wizard.components.address;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.data.legacy.CityLookup;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.UiComponentsHorizontalContainerBinding;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.components.AddressComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMAddress;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.InputTextField;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: AddressIT.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u0000H\u0002J\b\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/address/AddressIT;", "", "parent", "Lcom/moneyfarm/sections/wizard/components/AddressComponent;", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAddress;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/sections/wizard/components/AddressComponent;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAddress;Lcom/moneyfarm/core/Datamanager;)V", "getParent", "()Lcom/moneyfarm/sections/wizard/components/AddressComponent;", "getComponent", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAddress;", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mStreetName", "Lcom/moneyfarm/ui/CellFormItemInputText;", "mBuildingNumber", "mBuilding", "mPostCode", "mTownPicker", "Lcom/moneyfarm/ui/CellFormItemSelectionDetailed;", "mCountry", "mTimer", "Landroid/os/CountDownTimer;", "getItems", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "items", "Lcom/moneyfarm/data/legacy/CityLookup;", "setupComponent", "updateComponent", "", "setAddress", "town", "", "province", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AddressIT {
    public static final int $stable = 8;
    private final VMAddress component;
    private final Datamanager datamanager;
    private final CellFormItemInputText mBuilding;
    private final CellFormItemInputText mBuildingNumber;
    private final CellFormItemInputText mCountry;
    private final HeaderSimple mHeader;
    private final CellFormItemInputText mPostCode;
    private final CellFormItemInputText mStreetName;
    private CountDownTimer mTimer;
    private final CellFormItemSelectionDetailed mTownPicker;
    private final AddressComponent parent;

    public AddressIT(AddressComponent parent, VMAddress component, Datamanager datamanager) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.parent = parent;
        this.component = component;
        this.datamanager = datamanager;
        Context context = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeader = headerSimple;
        Context context2 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CellFormItemInputText cellFormItemInputText = new CellFormItemInputText(context2);
        cellFormItemInputText.setId(R.id.wizard_address_component_street_name);
        this.mStreetName = cellFormItemInputText;
        Context context3 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        CellFormItemInputText cellFormItemInputText2 = new CellFormItemInputText(context3);
        cellFormItemInputText2.setId(R.id.wizard_address_component_building_number);
        this.mBuildingNumber = cellFormItemInputText2;
        Context context4 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        CellFormItemInputText cellFormItemInputText3 = new CellFormItemInputText(context4);
        cellFormItemInputText3.setId(R.id.wizard_address_component_building);
        this.mBuilding = cellFormItemInputText3;
        Context context5 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        CellFormItemInputText cellFormItemInputText4 = new CellFormItemInputText(context5);
        cellFormItemInputText4.setId(R.id.wizard_address_component_post_code);
        this.mPostCode = cellFormItemInputText4;
        Context context6 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context6);
        cellFormItemSelectionDetailed.setId(R.id.wizard_address_component_town);
        this.mTownPicker = cellFormItemSelectionDetailed;
        Context context7 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        CellFormItemInputText cellFormItemInputText5 = new CellFormItemInputText(context7);
        cellFormItemInputText5.setId(R.id.wizard_address_component_country);
        this.mCountry = cellFormItemInputText5;
        parent.setup(headerSimple);
        parent.getContentWrapper().addView(headerSimple);
        HeaderSimple.setSubtitle$default(headerSimple, component.getTitle(), 0, 2, null);
        cellFormItemInputText.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17643getWizardComponentAddressStreetNameJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
        cellFormItemInputText.getInput().setInputType(8192);
        parent.getContentWrapper().addView(cellFormItemInputText);
        cellFormItemInputText2.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17638getWizardComponentAddressBuildingNumberJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText2, true, false, false, 6, null);
        EditText input = cellFormItemInputText2.getInput();
        input.setInputType(8192);
        input.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(component.getBuildingNumberMaxLength())});
        CellFormItem.setPaddingRes$default(cellFormItemInputText2, null, null, Integer.valueOf(R.dimen.CommonMargin4), null, 11, null);
        cellFormItemInputText3.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17637getWizardComponentAddressBuildingJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText3, true, false, false, 6, null);
        cellFormItemInputText3.getInput().setInputType(8192);
        CellFormItem.setPaddingRes$default(cellFormItemInputText3, Integer.valueOf(R.dimen.CommonMargin4), null, null, null, 14, null);
        UiComponentsHorizontalContainerBinding inflate = UiComponentsHorizontalContainerBinding.inflate(LayoutInflater.from(parent.getContentWrapper().getContext()), parent.getContentWrapper(), false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.leftContainer.addView(cellFormItemInputText2);
        inflate.rightContainer.addView(cellFormItemInputText3);
        parent.getContentWrapper().addView(inflate.getRoot());
        cellFormItemInputText4.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17642getWizardComponentAddressPostcodeJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText4, true, false, false, 6, null);
        EditText input2 = cellFormItemInputText4.getInput();
        input2.setInputType(2);
        input2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(component.getPostCodeMaxLengthIT())});
        parent.getContentWrapper().addView(cellFormItemInputText4);
        cellFormItemSelectionDetailed.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17644getWizardComponentAddressTownJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed, true, false, false, 6, null);
        CellFormItemSelectionDetailed.showChevron$default(cellFormItemSelectionDetailed, false, 1, null);
        parent.getContentWrapper().addView(cellFormItemSelectionDetailed);
        cellFormItemInputText5.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17639getWizardComponentAddressCountryJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText5, true, false, false, 6, null);
        parent.getContentWrapper().addView(cellFormItemInputText5);
        cellFormItemInputText.setEditorActionNext(cellFormItemInputText2);
        cellFormItemInputText2.setEditorActionNext(cellFormItemInputText3);
        cellFormItemInputText3.setEditorActionNext(cellFormItemInputText4);
        cellFormItemInputText4.setEditorActionNext(null);
        setupComponent();
    }

    public final VMAddress getComponent() {
        return this.component;
    }

    public final AddressComponent getParent() {
        return this.parent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FormCellSelectionDetailed> getItems(List<CityLookup> items) {
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            for (CityLookup cityLookup : items) {
                if (cityLookup.getCity().length() != 0) {
                    arrayList.add(new AddressIT$getItems$1$1(cityLookup, this));
                }
            }
        }
        return arrayList;
    }

    private final AddressIT setupComponent() {
        this.parent.setup(this.mStreetName, this.component.getStreetName(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressIT.setupComponent$lambda$9(AddressIT.this, (CharSequence) obj);
                return unit;
            }
        });
        this.parent.setup(this.mBuildingNumber, this.component.getBuildingNumber(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressIT.setupComponent$lambda$10(AddressIT.this, (CharSequence) obj);
                return unit;
            }
        });
        this.parent.setup(this.mBuilding, this.component.getBuilding(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressIT.setupComponent$lambda$11(AddressIT.this, (CharSequence) obj);
                return unit;
            }
        });
        this.parent.setup(this.mPostCode, this.component.getPostCode(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressIT.setupComponent$lambda$12(AddressIT.this, (CharSequence) obj);
                return unit;
            }
        });
        this.mTownPicker.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressIT.setupComponent$lambda$15(AddressIT.this, view);
            }
        });
        this.mCountry.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13297getCountriesITJxLJQgU(), new MfSParam[0]));
        if (this.parent.getMultiComponentPage().singleComponentMode()) {
            CellFormItem.showKeyboard$default(this.mStreetName, null, 1, null);
        }
        updateComponent();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$9(AddressIT addressIT, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressIT.component.setStreetName(it.toString());
        addressIT.updateComponent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$10(AddressIT addressIT, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressIT.component.setBuildingNumber(it.toString());
        addressIT.updateComponent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$11(AddressIT addressIT, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressIT.component.setBuilding(it.toString());
        addressIT.updateComponent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$12(AddressIT addressIT, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressIT.component.setPostCode(it.toString());
        addressIT.updateComponent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.moneyfarm.dialogs.BottomSheetSearchDialog] */
    public static final void setupComponent$lambda$15(final AddressIT addressIT, View view) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BottomSheetSearchDialog().show(addressIT.parent.getMultiComponentPage().getPageFragmentManager(), addressIT.parent.getMultiComponentPage().getPageFragmentVew(), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17633getWizardCommonPickerSearchHintJxLJQgU(), new MfSParam[0]), addressIT.getItems(null), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$setupComponent$5$1
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
            public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(item, "item");
                dialog.dismiss();
            }
        }, new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressIT.setupComponent$lambda$15$lambda$13(AddressIT.this, objectRef, (InputTextField) obj);
                return unit;
            }
        }).setOnDismissListener(new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressIT.setupComponent$lambda$15$lambda$14(AddressIT.this, (BottomSheetDialogFragment) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$15$lambda$13(final AddressIT addressIT, final Ref.ObjectRef objectRef, final InputTextField inputTextField) {
        Intrinsics.checkNotNullParameter(inputTextField, "inputTextField");
        if (addressIT.mTimer == null) {
            addressIT.mTimer = new CountDownTimer() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$setupComponent$5$2$1
                @Override // android.os.CountDownTimer
                public void onTick(long millisUntilFinished) {
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(400L, 400L);
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    Datamanager datamanager;
                    List<? extends FormCellSelectionDetailed> items;
                    String obj = InputTextField.this.getText().toString();
                    if (obj.length() < 2) {
                        BottomSheetSearchDialog bottomSheetSearchDialog = objectRef.element;
                        if (bottomSheetSearchDialog != null) {
                            items = addressIT.getItems(null);
                            bottomSheetSearchDialog.onItemsChanged(items);
                            return;
                        }
                        return;
                    }
                    BottomSheetSearchDialog bottomSheetSearchDialog2 = objectRef.element;
                    if (bottomSheetSearchDialog2 != null) {
                        bottomSheetSearchDialog2.setLoading(true);
                    }
                    datamanager = addressIT.datamanager;
                    FragmentActivity pageActivity = addressIT.getParent().getMultiComponentPage().getPageActivity();
                    final Ref.ObjectRef<BottomSheetSearchDialog> objectRef2 = objectRef;
                    final AddressIT addressIT2 = addressIT;
                    datamanager.cityLookup(pageActivity, obj, new MfClientManager.MFCallback<List<? extends CityLookup>>() { // from class: com.moneyfarm.sections.wizard.components.address.AddressIT$setupComponent$5$2$1$onFinish$1
                        @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                        public /* bridge */ /* synthetic */ void onResponse(List<? extends CityLookup> list) {
                            onResponse2((List<CityLookup>) list);
                        }

                        /* renamed from: onResponse, reason: avoid collision after fix types in other method */
                        public void onResponse2(List<CityLookup> response) {
                            List<? extends FormCellSelectionDetailed> items2;
                            BottomSheetSearchDialog bottomSheetSearchDialog3 = objectRef2.element;
                            if (bottomSheetSearchDialog3 != null) {
                                bottomSheetSearchDialog3.setLoading(false);
                            }
                            BottomSheetSearchDialog bottomSheetSearchDialog4 = objectRef2.element;
                            if (bottomSheetSearchDialog4 != null) {
                                items2 = addressIT2.getItems(response != null ? CollectionsKt.filterNotNull(response) : null);
                                bottomSheetSearchDialog4.onItemsChanged(items2);
                            }
                        }

                        @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                        public void onFailure(MfError error) {
                            BottomSheetSearchDialog bottomSheetSearchDialog3 = objectRef2.element;
                            if (bottomSheetSearchDialog3 != null) {
                                bottomSheetSearchDialog3.setLoading(false);
                            }
                        }
                    });
                }
            };
        }
        CountDownTimer countDownTimer = addressIT.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = addressIT.mTimer;
        if (countDownTimer2 != null) {
            countDownTimer2.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$15$lambda$14(AddressIT addressIT, BottomSheetDialogFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CountDownTimer countDownTimer = addressIT.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        addressIT.mTimer = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateComponent() {
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = this.mTownPicker;
        String town = this.component.getTown();
        cellFormItemSelectionDetailed.setText((town == null || town.length() <= 0) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17634getWizardCommonPickerTitleJxLJQgU(), new MfSParam[0]) : this.component.getTown());
        this.mTownPicker.setFooter(this.component.getProvince());
        CustomizationUtils.INSTANCE.setEnabled((View) this.mCountry, false, false);
        CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) this.mCountry.getInput(), false, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAddress(String town, String province) {
        this.component.setTown(town);
        this.component.setProvince(province);
    }
}
