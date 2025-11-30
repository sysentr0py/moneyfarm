package com.moneyfarm.sections.wizard.components.address;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.data.legacy.Address;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.UiComponentsHorizontalContainerBinding;
import com.moneyfarm.databinding.UiComponentsHorizontalInputTextAndButtonBinding;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.components.AbsComponent;
import com.moneyfarm.sections.wizard.components.AddressComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMAddress;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.FormItemView;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.InputTextField;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import defpackage.isNotAttached;
import io.sentry.SentryLockReason;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* compiled from: AddressUK.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010$H\u0002J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u0000H\u0002J\u001a\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020 2\b\u0010.\u001a\u0004\u0018\u00010'H\u0002J\b\u0010/\u001a\u00020,H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/address/AddressUK;", "", "parent", "Lcom/moneyfarm/sections/wizard/components/AddressComponent;", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAddress;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/sections/wizard/components/AddressComponent;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAddress;Lcom/moneyfarm/core/Datamanager;)V", "getParent", "()Lcom/moneyfarm/sections/wizard/components/AddressComponent;", "getComponent", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMAddress;", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mPostCode", "Lcom/moneyfarm/ui/FormItemView;", "mPostCodeInput", "Lcom/moneyfarm/ui/InputTextField;", "mPostCodeButton", "Lcom/moneyfarm/ui/ButtonSimple;", "mBtnAddManually", "Lcom/moneyfarm/ds/components/LinkSimple;", "mBuilding", "Lcom/moneyfarm/ui/CellFormItemInputText;", "mFlat", "mBuildingNumber", "mStreetName", "mTown", "mCountry", "mPostCodeValue", "", "mTimer", "Landroid/os/CountDownTimer;", "getItems", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "items", "Lcom/moneyfarm/data/legacy/Address;", "onSearch", "", "setupComponent", "setAddress", "", "postCode", SentryLockReason.JsonKeys.ADDRESS, "showContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AddressUK {
    public static final int $stable = 8;
    private final VMAddress component;
    private final Datamanager datamanager;
    private final LinkSimple mBtnAddManually;
    private final CellFormItemInputText mBuilding;
    private final CellFormItemInputText mBuildingNumber;
    private final CellFormItemInputText mCountry;
    private final CellFormItemInputText mFlat;
    private final HeaderSimple mHeader;
    private final FormItemView mPostCode;
    private final ButtonSimple mPostCodeButton;
    private final InputTextField mPostCodeInput;
    private String mPostCodeValue;
    private final CellFormItemInputText mStreetName;
    private CountDownTimer mTimer;
    private final CellFormItemInputText mTown;
    private final AddressComponent parent;

    public AddressUK(AddressComponent parent, VMAddress component, Datamanager datamanager) {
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
        FormItemView formItemView = new FormItemView(context2, null, 0, 6, null);
        formItemView.setId(R.id.wizard_address_component_post_code);
        this.mPostCode = formItemView;
        Context context3 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        CellFormItemInputText cellFormItemInputText = new CellFormItemInputText(context3);
        cellFormItemInputText.setId(R.id.wizard_address_component_building);
        this.mBuilding = cellFormItemInputText;
        Context context4 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        CellFormItemInputText cellFormItemInputText2 = new CellFormItemInputText(context4);
        cellFormItemInputText2.setId(R.id.wizard_address_component_flat);
        this.mFlat = cellFormItemInputText2;
        Context context5 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        CellFormItemInputText cellFormItemInputText3 = new CellFormItemInputText(context5);
        cellFormItemInputText3.setId(R.id.wizard_address_component_building_number);
        this.mBuildingNumber = cellFormItemInputText3;
        Context context6 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        CellFormItemInputText cellFormItemInputText4 = new CellFormItemInputText(context6);
        cellFormItemInputText4.setId(R.id.wizard_address_component_street_name);
        this.mStreetName = cellFormItemInputText4;
        Context context7 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        CellFormItemInputText cellFormItemInputText5 = new CellFormItemInputText(context7);
        cellFormItemInputText5.setId(R.id.wizard_address_component_town);
        this.mTown = cellFormItemInputText5;
        Context context8 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        CellFormItemInputText cellFormItemInputText6 = new CellFormItemInputText(context8);
        cellFormItemInputText6.setId(R.id.wizard_address_component_country);
        this.mCountry = cellFormItemInputText6;
        this.mPostCodeValue = "";
        parent.setup(headerSimple);
        parent.getContentWrapper().addView(headerSimple);
        HeaderSimple.setSubtitle$default(headerSimple, component.getTitle(), 0, 2, null);
        isNotAttached.setPaddingRes$default(formItemView, null, null, null, Integer.valueOf(R.dimen.CommonMargin8), 7, null);
        formItemView.setTopContentWrapperMargin(Integer.valueOf(parent.itemView.getResources().getDimensionPixelSize(R.dimen.CommonMargin16)), Integer.valueOf(parent.itemView.getResources().getDimensionPixelSize(R.dimen.CommonMargin4)), Integer.valueOf(parent.itemView.getResources().getDimensionPixelSize(R.dimen.CommonMargin16)), 0);
        formItemView.collapseBottomIfEmpty(true);
        UiComponentsHorizontalInputTextAndButtonBinding inflate = UiComponentsHorizontalInputTextAndButtonBinding.inflate(LayoutInflater.from(parent.itemView.getContext()), parent.getContentWrapper(), false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        formItemView.setContent(root);
        formItemView.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17642getWizardComponentAddressPostcodeJxLJQgU(), new MfSParam[0]));
        ButtonSimple buttonSimple = inflate.buttonSimple;
        Intrinsics.checkNotNullExpressionValue(buttonSimple, "buttonSimple");
        this.mPostCodeButton = buttonSimple;
        buttonSimple.setId(R.id.wizard_address_component_post_code_button);
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17635getWizardCommonSearchJxLJQgU(), new MfSParam[0]), false, 2, null);
        InputTextField inputTextField = inflate.inputTextField;
        Intrinsics.checkNotNullExpressionValue(inputTextField, "inputTextField");
        this.mPostCodeInput = inputTextField;
        inputTextField.setId(R.id.wizard_address_component_post_code_input);
        EditText input = inputTextField.getInput();
        input.setImeOptions(3);
        input.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda8
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AddressUK.lambda$8$lambda$7(AddressUK.this, textView, i, keyEvent);
            }
        });
        parent.getContentWrapper().addView(formItemView);
        Context context9 = parent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        LinkSimple linkSimple = new LinkSimple(context9);
        LinkSimple linkSimple2 = linkSimple;
        parent.getContentWrapper().addView(linkSimple2);
        isNotAttached.setupPadding(linkSimple2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17636getWizardComponentAddressAddAddressManuallyJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressUK.this.showContent();
            }
        });
        this.mBtnAddManually = linkSimple;
        cellFormItemInputText.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17637getWizardComponentAddressBuildingJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
        cellFormItemInputText.getInput().setInputType(8192);
        cellFormItemInputText.setVisibility(8);
        parent.getContentWrapper().addView(cellFormItemInputText);
        cellFormItemInputText2.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17640getWizardComponentAddressFlatJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText2, true, false, false, 6, null);
        cellFormItemInputText2.getInput().setInputType(8192);
        CellFormItem.setPaddingRes$default(cellFormItemInputText2, null, null, Integer.valueOf(R.dimen.CommonMargin4), null, 11, null);
        cellFormItemInputText2.setVisibility(8);
        cellFormItemInputText3.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17638getWizardComponentAddressBuildingNumberJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText3, true, false, false, 6, null);
        EditText input2 = cellFormItemInputText3.getInput();
        input2.setInputType(8192);
        input2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(component.getBuildingNumberMaxLength())});
        CellFormItem.setPaddingRes$default(cellFormItemInputText3, Integer.valueOf(R.dimen.CommonMargin4), null, null, null, 14, null);
        cellFormItemInputText3.setVisibility(8);
        UiComponentsHorizontalContainerBinding inflate2 = UiComponentsHorizontalContainerBinding.inflate(LayoutInflater.from(parent.getContentWrapper().getContext()), parent.getContentWrapper(), false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        inflate2.leftContainer.addView(cellFormItemInputText2);
        inflate2.rightContainer.addView(cellFormItemInputText3);
        parent.getContentWrapper().addView(inflate2.getRoot());
        cellFormItemInputText4.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17643getWizardComponentAddressStreetNameJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText4, true, false, false, 6, null);
        cellFormItemInputText4.getInput().setInputType(8192);
        cellFormItemInputText4.setVisibility(8);
        parent.getContentWrapper().addView(cellFormItemInputText4);
        cellFormItemInputText5.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17644getWizardComponentAddressTownJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText5, true, false, false, 6, null);
        cellFormItemInputText5.getInput().setInputType(8192);
        cellFormItemInputText5.setVisibility(8);
        parent.getContentWrapper().addView(cellFormItemInputText5);
        cellFormItemInputText6.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17639getWizardComponentAddressCountryJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText6, true, false, false, 6, null);
        cellFormItemInputText6.setVisibility(8);
        parent.getContentWrapper().addView(cellFormItemInputText6);
        inputTextField.setOnEditorEnter(new Function0() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _init_$lambda$12;
                _init_$lambda$12 = AddressUK._init_$lambda$12(AddressUK.this);
                return _init_$lambda$12;
            }
        });
        cellFormItemInputText.setEditorActionNext(cellFormItemInputText2);
        cellFormItemInputText2.setEditorActionNext(cellFormItemInputText3);
        cellFormItemInputText3.setEditorActionNext(cellFormItemInputText4);
        cellFormItemInputText4.setEditorActionNext(cellFormItemInputText5);
        cellFormItemInputText5.setEditorActionNext(null);
        setupComponent();
    }

    public final VMAddress getComponent() {
        return this.component;
    }

    public final AddressComponent getParent() {
        return this.parent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final boolean lambda$8$lambda$7(AddressUK addressUK, TextView textView, int i, KeyEvent keyEvent) {
        if (i == 3) {
            return addressUK.onSearch();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$12(AddressUK addressUK) {
        addressUK.mBuilding.showKeyboard(0L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FormCellSelectionDetailed> getItems(List<Address> items) {
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(new AddressUK$getItems$1$1((Address) it.next(), this));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, com.moneyfarm.dialogs.BottomSheetSearchDialog] */
    public final boolean onSearch() {
        String obj = this.mPostCodeInput.getText().toString();
        if (!MfStringUtils.INSTANCE.isValidGBPostcode(obj)) {
            return true;
        }
        this.mPostCodeValue = obj;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomSheetSearchDialog onDismissListener = new BottomSheetSearchDialog().show(this.parent.getMultiComponentPage().getPageFragmentManager(), this.parent.getMultiComponentPage().getPageFragmentVew(), this.mPostCodeValue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17633getWizardCommonPickerSearchHintJxLJQgU(), new MfSParam[0]), getItems(null), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$onSearch$1
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
            public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(item, "item");
                dialog.dismiss();
            }
        }, new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit onSearch$lambda$14;
                onSearch$lambda$14 = AddressUK.onSearch$lambda$14(AddressUK.this, objectRef, (InputTextField) obj2);
                return onSearch$lambda$14;
            }
        }).setOnDismissListener(new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit onSearch$lambda$15;
                onSearch$lambda$15 = AddressUK.onSearch$lambda$15(AddressUK.this, (BottomSheetDialogFragment) obj2);
                return onSearch$lambda$15;
            }
        });
        Context context = this.mPostCode.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinkSimple linkSimple = new LinkSimple(context);
        LinkSimple linkSimple2 = linkSimple;
        isNotAttached.setupPadding(linkSimple2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17641getWizardComponentAddressPickerEnterManuallyJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressUK.onSearch$lambda$17$lambda$16(AddressUK.this, objectRef, view);
            }
        });
        Unit unit = Unit.INSTANCE;
        objectRef.element = onDismissListener.setCustomView(linkSimple2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSearch$lambda$14(final AddressUK addressUK, final Ref.ObjectRef objectRef, final InputTextField inputTextField) {
        Intrinsics.checkNotNullParameter(inputTextField, "inputTextField");
        if (addressUK.mTimer == null) {
            addressUK.mTimer = new CountDownTimer() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$onSearch$2$1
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
                            items = addressUK.getItems(null);
                            bottomSheetSearchDialog.onItemsChanged(items);
                            return;
                        }
                        return;
                    }
                    BottomSheetSearchDialog bottomSheetSearchDialog2 = objectRef.element;
                    if (bottomSheetSearchDialog2 != null) {
                        bottomSheetSearchDialog2.setLoading(true);
                    }
                    datamanager = addressUK.datamanager;
                    FragmentActivity pageActivity = addressUK.getParent().getMultiComponentPage().getPageActivity();
                    final Ref.ObjectRef<BottomSheetSearchDialog> objectRef2 = objectRef;
                    final AddressUK addressUK2 = addressUK;
                    datamanager.getAddressesForPostCode(pageActivity, obj, new MfClientManager.MFCallback<Address.AddressList>() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$onSearch$2$1$onFinish$1
                        @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                        public void onResponse(Address.AddressList response) {
                            List<? extends FormCellSelectionDetailed> items2;
                            Address[] results;
                            BottomSheetSearchDialog bottomSheetSearchDialog3 = objectRef2.element;
                            if (bottomSheetSearchDialog3 != null) {
                                bottomSheetSearchDialog3.setLoading(false);
                            }
                            BottomSheetSearchDialog bottomSheetSearchDialog4 = objectRef2.element;
                            if (bottomSheetSearchDialog4 != null) {
                                items2 = addressUK2.getItems((response == null || (results = response.getResults()) == null) ? null : ArraysKt.filterNotNull(results));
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
        String obj = inputTextField.getText().toString();
        String cleanPostcode = MfStringUtils.INSTANCE.getCleanPostcode(obj);
        if (!Intrinsics.areEqual(cleanPostcode, obj)) {
            inputTextField.setText(cleanPostcode);
            return Unit.INSTANCE;
        }
        if (!MfStringUtils.INSTANCE.isValidGBPostcode(cleanPostcode)) {
            return Unit.INSTANCE;
        }
        addressUK.mPostCodeValue = cleanPostcode;
        CountDownTimer countDownTimer = addressUK.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = addressUK.mTimer;
        if (countDownTimer2 != null) {
            countDownTimer2.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSearch$lambda$15(AddressUK addressUK, BottomSheetDialogFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CountDownTimer countDownTimer = addressUK.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        addressUK.mTimer = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onSearch$lambda$17$lambda$16(AddressUK addressUK, Ref.ObjectRef objectRef, View view) {
        addressUK.setAddress(addressUK.mPostCodeValue, null);
        BottomSheetSearchDialog bottomSheetSearchDialog = (BottomSheetSearchDialog) objectRef.element;
        if (bottomSheetSearchDialog != null) {
            bottomSheetSearchDialog.dismiss();
        }
    }

    private final AddressUK setupComponent() {
        this.mPostCodeButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressUK.this.onSearch();
            }
        });
        this.parent.setup(this.mPostCodeInput, this.component.getPostCode(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressUK.setupComponent$lambda$20(AddressUK.this, (CharSequence) obj);
                return unit;
            }
        });
        setupComponent$checkPostCode(this);
        this.parent.setup(this.mBuilding, this.component.getBuilding(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressUK.setupComponent$lambda$21(AddressUK.this, (CharSequence) obj);
                return unit;
            }
        });
        this.parent.setup(this.mFlat, this.component.getFlat(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressUK.setupComponent$lambda$22(AddressUK.this, (CharSequence) obj);
                return unit;
            }
        });
        this.parent.setup(this.mBuildingNumber, this.component.getBuildingNumber(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressUK.setupComponent$lambda$23(AddressUK.this, (CharSequence) obj);
                return unit;
            }
        });
        this.parent.setup(this.mStreetName, this.component.getStreetName(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressUK.setupComponent$lambda$24(AddressUK.this, (CharSequence) obj);
                return unit;
            }
        });
        this.parent.setup(this.mTown, this.component.getTown(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AddressUK.setupComponent$lambda$25(AddressUK.this, (CharSequence) obj);
                return unit;
            }
        });
        this.mCountry.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13296getCountriesGBJxLJQgU(), new MfSParam[0]));
        String building = this.component.getBuilding();
        if (building == null || building.length() <= 0) {
            String flat = this.component.getFlat();
            if (flat == null || flat.length() <= 0) {
                String buildingNumber = this.component.getBuildingNumber();
                if (buildingNumber == null || buildingNumber.length() <= 0) {
                    String streetName = this.component.getStreetName();
                    if (streetName == null || streetName.length() <= 0) {
                        String town = this.component.getTown();
                        if (town != null && town.length() > 0) {
                            showContent();
                        }
                    } else {
                        showContent();
                    }
                } else {
                    showContent();
                }
            } else {
                showContent();
            }
        } else {
            showContent();
        }
        CustomizationUtils.INSTANCE.setEnabled((View) this.mCountry, false, false);
        CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) this.mCountry.getInput(), false, false, 4, (Object) null);
        if (this.parent.getMultiComponentPage().singleComponentMode()) {
            FormItemView.showKeyboard$default(this.mPostCode, null, 1, null);
        }
        return this;
    }

    private static final void setupComponent$checkPostCode(final AddressUK addressUK) {
        addressUK.mPostCode.setError(false);
        boolean isValidGBPostcode = MfStringUtils.INSTANCE.isValidGBPostcode(addressUK.component.getPostCode());
        if (addressUK.mPostCodeInput.getText().length() > 0 && !isValidGBPostcode) {
            addressUK.parent.lazyValidation(new Function0() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = AddressUK.setupComponent$checkPostCode$lambda$19(AddressUK.this);
                    return unit;
                }
            });
        } else {
            AbsComponent.lazyValidation$default(addressUK.parent, null, 1, null);
        }
        addressUK.mPostCodeButton.setEnabled(isValidGBPostcode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$checkPostCode$lambda$19(AddressUK addressUK) {
        addressUK.mPostCode.setError(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$20(AddressUK addressUK, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressUK.component.setPostCode(it.toString());
        String obj = addressUK.mPostCodeInput.getText().toString();
        String cleanPostcode = MfStringUtils.INSTANCE.getCleanPostcode(obj);
        if (!StringsKt.equals$default(cleanPostcode, obj, false, 2, null)) {
            addressUK.mPostCodeInput.setText(cleanPostcode);
        }
        setupComponent$checkPostCode(addressUK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$21(AddressUK addressUK, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressUK.component.setBuilding(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$22(AddressUK addressUK, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressUK.component.setFlat(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$23(AddressUK addressUK, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressUK.component.setBuildingNumber(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$24(AddressUK addressUK, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressUK.component.setStreetName(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$25(AddressUK addressUK, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        addressUK.component.setTown(it.toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAddress(String postCode, final Address address) {
        String str;
        String building;
        String str2;
        String str3;
        String str4;
        String postCode2;
        this.component.setPostCode(postCode);
        VMAddress vMAddress = this.component;
        if (address == null || (str = address.getFlat()) == null) {
            str = "";
        }
        vMAddress.setFlat(str);
        VMAddress vMAddress2 = this.component;
        if ((address == null || (building = address.getBuilding()) == null) && (building = this.component.getBuilding()) == null) {
            building = "";
        }
        vMAddress2.setBuilding(building);
        VMAddress vMAddress3 = this.component;
        if (address == null || (str2 = address.getBuildingNumber()) == null) {
            str2 = "";
        }
        vMAddress3.setBuildingNumber(str2);
        VMAddress vMAddress4 = this.component;
        if (address == null || (str3 = address.getStreetName()) == null) {
            str3 = "";
        }
        vMAddress4.setStreetName(str3);
        VMAddress vMAddress5 = this.component;
        if (address == null || (str4 = address.getTown()) == null) {
            str4 = "";
        }
        vMAddress5.setTown(str4);
        this.component.setPostCode(((address == null || (postCode2 = address.getPostcode()) == null) && (postCode2 = this.component.getPostCode()) == null) ? "" : postCode2);
        this.mPostCodeInput.setText(this.component.getPostCode());
        this.mBuilding.setText(this.component.getBuilding());
        this.mFlat.setText(this.component.getFlat());
        this.mBuildingNumber.setText(this.component.getBuildingNumber());
        this.mStreetName.setText(this.component.getStreetName());
        this.mTown.setText(this.component.getTown());
        this.parent.itemView.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.address.AddressUK$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AddressUK.setAddress$lambda$26(AddressUK.this, address);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAddress$lambda$26(AddressUK addressUK, Address address) {
        addressUK.showContent();
        if (address == null) {
            addressUK.mPostCode.showKeyboard(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showContent() {
        this.mBtnAddManually.setVisibility(8);
        this.mBuilding.setVisibility(0);
        this.mFlat.setVisibility(0);
        this.mBuildingNumber.setVisibility(0);
        this.mStreetName.setVisibility(0);
        this.mTown.setVisibility(0);
        this.mCountry.setVisibility(0);
    }
}
