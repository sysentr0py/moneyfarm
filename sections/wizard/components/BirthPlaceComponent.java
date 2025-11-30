package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.legacy.CityLookup;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMBirthPlace;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.InputTextField;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import defpackage.getReadableAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* compiled from: BirthPlaceComponent.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000fH\u0002J&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u000fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020!H\u0002J\u0010\u0010$\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/BirthPlaceComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/core/Datamanager;)V", "countries", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/Country;", "", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mCountry", "Lcom/moneyfarm/ui/CellFormItemSelectionDetailed;", "mTownPicker", "mTownInput", "Lcom/moneyfarm/ui/CellFormItemInputText;", "mTimer", "Landroid/os/CountDownTimer;", "getCountryItems", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMBirthPlace;", "items", "getCityLookupItems", "Lcom/moneyfarm/data/legacy/CityLookup;", "setupComponent", "", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "onBottomSheetDismissed", "updateComponent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BirthPlaceComponent extends AbsComponent {
    public static final int $stable = 8;
    private Pair<Country, ? extends List<Country>> countries;
    private final Datamanager datamanager;
    private final CellFormItemSelectionDetailed mCountry;
    private final HeaderSimple mHeader;
    private CountDownTimer mTimer;
    private final CellFormItemInputText mTownInput;
    private final CellFormItemSelectionDetailed mTownPicker;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ BirthPlaceComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, Datamanager datamanager, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public BirthPlaceComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, Datamanager datamanager) {
        super(r10, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.datamanager = datamanager;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeader = headerSimple;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context2);
        this.mCountry = cellFormItemSelectionDetailed;
        this.itemView.setId(R.id.wizard_birthplace_component);
        setup(headerSimple);
        binding.contentWrapper.addView(headerSimple);
        CellFormItemSelectionDetailed.showChevron$default(cellFormItemSelectionDetailed, false, 1, null);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed, true, false, false, 6, null);
        cellFormItemSelectionDetailed.setId(R.id.wizard_birthplace_component_country);
        binding.contentWrapper.addView(cellFormItemSelectionDetailed);
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed2 = new CellFormItemSelectionDetailed(context3);
        this.mTownPicker = cellFormItemSelectionDetailed2;
        CellFormItemSelectionDetailed.showChevron$default(cellFormItemSelectionDetailed2, false, 1, null);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed2, true, false, false, 6, null);
        cellFormItemSelectionDetailed2.setId(R.id.wizard_birthplace_component_town_picker);
        binding.contentWrapper.addView(cellFormItemSelectionDetailed2);
        Context context4 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        CellFormItemInputText cellFormItemInputText = new CellFormItemInputText(context4);
        this.mTownInput = cellFormItemInputText;
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
        cellFormItemInputText.getInput().setInputType(8192);
        cellFormItemInputText.setEditorActionNext(null);
        cellFormItemInputText.setId(R.id.wizard_birthplace_component_town_input);
        binding.contentWrapper.addView(cellFormItemInputText);
    }

    private final List<FormCellSelectionDetailed> getCountryItems(VMBirthPlace component, List<Country> items) {
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            for (Country country : items) {
                if (country.getName().length() != 0) {
                    arrayList.add(new BirthPlaceComponent$getCountryItems$1$1(country, this, component));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FormCellSelectionDetailed> getCityLookupItems(VMBirthPlace component, List<CityLookup> items) {
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            for (CityLookup cityLookup : items) {
                if (cityLookup.getCity().length() != 0) {
                    arrayList.add(new BirthPlaceComponent$getCityLookupItems$1$1(cityLookup, component, this));
                }
            }
        }
        return arrayList;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMBirthPlace) {
            Datamanager.Companion companion = Datamanager.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.countries = companion.getCountries(context);
            HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            this.mCountry.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17645getWizardComponentBirthPlaceCountryJxLJQgU(), new MfSParam[0]));
            this.mTownPicker.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17646getWizardComponentBirthPlaceTownJxLJQgU(), new MfSParam[0]));
            this.mTownInput.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17646getWizardComponentBirthPlaceTownJxLJQgU(), new MfSParam[0]));
            this.mCountry.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BirthPlaceComponent.setupComponent$lambda$6(BirthPlaceComponent.this, component, view);
                }
            });
            this.mTownPicker.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BirthPlaceComponent.setupComponent$lambda$9(BirthPlaceComponent.this, component, view);
                }
            });
            this.mTownInput.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = BirthPlaceComponent.setupComponent$lambda$10(VMComponent.this, (Editable) obj);
                    return unit;
                }
            });
            updateComponent((VMBirthPlace) component);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$6(final BirthPlaceComponent birthPlaceComponent, VMComponent vMComponent, View view) {
        BottomSheetSearchDialog show;
        Pair<Country, ? extends List<Country>> pair = birthPlaceComponent.countries;
        Pair<Country, ? extends List<Country>> pair2 = null;
        if (pair == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countries");
            pair = null;
        }
        List<Country> mutableList = CollectionsKt.toMutableList((Collection) pair.getSecond());
        Pair<Country, ? extends List<Country>> pair3 = birthPlaceComponent.countries;
        if (pair3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countries");
        } else {
            pair2 = pair3;
        }
        Country first = pair2.getFirst();
        if (first != null) {
            mutableList.add(first);
        }
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$setupComponent$lambda$6$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Country) t).getNormalizedLowercaseName(), ((Country) t2).getNormalizedLowercaseName());
                }
            });
        }
        show = new BottomSheetSearchDialog().show(birthPlaceComponent.getParent().getPageFragmentManager(), birthPlaceComponent.getParent().getPageFragmentVew(), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17633getWizardCommonPickerSearchHintJxLJQgU(), new MfSParam[0]), birthPlaceComponent.getCountryItems((VMBirthPlace) vMComponent, mutableList), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$setupComponent$1$2
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
            public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(item, "item");
                dialog.dismiss();
            }
        }, (r17 & 64) != 0 ? null : null);
        show.setOnDismissListener(new Function1() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = BirthPlaceComponent.setupComponent$lambda$6$lambda$5(BirthPlaceComponent.this, (BottomSheetDialogFragment) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$6$lambda$5(BirthPlaceComponent birthPlaceComponent, BottomSheetDialogFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        birthPlaceComponent.onBottomSheetDismissed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.moneyfarm.dialogs.BottomSheetSearchDialog] */
    public static final void setupComponent$lambda$9(final BirthPlaceComponent birthPlaceComponent, final VMComponent vMComponent, View view) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BottomSheetSearchDialog().show(birthPlaceComponent.getParent().getPageFragmentManager(), birthPlaceComponent.getParent().getPageFragmentVew(), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17633getWizardCommonPickerSearchHintJxLJQgU(), new MfSParam[0]), birthPlaceComponent.getCityLookupItems((VMBirthPlace) vMComponent, null), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$setupComponent$2$1
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
            public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(item, "item");
                dialog.dismiss();
            }
        }, new Function1() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = BirthPlaceComponent.setupComponent$lambda$9$lambda$7(BirthPlaceComponent.this, objectRef, vMComponent, (InputTextField) obj);
                return unit;
            }
        }).setOnDismissListener(new Function1() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = BirthPlaceComponent.setupComponent$lambda$9$lambda$8(BirthPlaceComponent.this, (BottomSheetDialogFragment) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$9$lambda$7(final BirthPlaceComponent birthPlaceComponent, final Ref.ObjectRef objectRef, final VMComponent vMComponent, final InputTextField inputTextField) {
        Intrinsics.checkNotNullParameter(inputTextField, "inputTextField");
        if (birthPlaceComponent.mTimer == null) {
            birthPlaceComponent.mTimer = new CountDownTimer() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$setupComponent$2$2$1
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
                    List<? extends FormCellSelectionDetailed> cityLookupItems;
                    String obj = InputTextField.this.getText().toString();
                    if (obj.length() < 2) {
                        BottomSheetSearchDialog bottomSheetSearchDialog = objectRef.element;
                        if (bottomSheetSearchDialog != null) {
                            cityLookupItems = birthPlaceComponent.getCityLookupItems((VMBirthPlace) vMComponent, null);
                            bottomSheetSearchDialog.onItemsChanged(cityLookupItems);
                            return;
                        }
                        return;
                    }
                    BottomSheetSearchDialog bottomSheetSearchDialog2 = objectRef.element;
                    if (bottomSheetSearchDialog2 != null) {
                        bottomSheetSearchDialog2.setLoading(true);
                    }
                    datamanager = birthPlaceComponent.datamanager;
                    FragmentActivity pageActivity = birthPlaceComponent.getParent().getPageActivity();
                    final Ref.ObjectRef<BottomSheetSearchDialog> objectRef2 = objectRef;
                    final BirthPlaceComponent birthPlaceComponent2 = birthPlaceComponent;
                    final VMComponent vMComponent2 = vMComponent;
                    datamanager.cityLookup(pageActivity, obj, new MfClientManager.MFCallback<List<? extends CityLookup>>() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$setupComponent$2$2$1$onFinish$1
                        @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                        public /* bridge */ /* synthetic */ void onResponse(List<? extends CityLookup> list) {
                            onResponse2((List<CityLookup>) list);
                        }

                        /* renamed from: onResponse, reason: avoid collision after fix types in other method */
                        public void onResponse2(List<CityLookup> response) {
                            List<? extends FormCellSelectionDetailed> cityLookupItems2;
                            BottomSheetSearchDialog bottomSheetSearchDialog3 = objectRef2.element;
                            if (bottomSheetSearchDialog3 != null) {
                                bottomSheetSearchDialog3.setLoading(false);
                            }
                            BottomSheetSearchDialog bottomSheetSearchDialog4 = objectRef2.element;
                            if (bottomSheetSearchDialog4 != null) {
                                cityLookupItems2 = birthPlaceComponent2.getCityLookupItems((VMBirthPlace) vMComponent2, response != null ? CollectionsKt.filterNotNull(response) : null);
                                bottomSheetSearchDialog4.onItemsChanged(cityLookupItems2);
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
        CountDownTimer countDownTimer = birthPlaceComponent.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = birthPlaceComponent.mTimer;
        if (countDownTimer2 != null) {
            countDownTimer2.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$9$lambda$8(BirthPlaceComponent birthPlaceComponent, BottomSheetDialogFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CountDownTimer countDownTimer = birthPlaceComponent.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        birthPlaceComponent.mTimer = null;
        birthPlaceComponent.onBottomSheetDismissed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$10(VMComponent vMComponent, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VMBirthPlace vMBirthPlace = (VMBirthPlace) vMComponent;
        vMBirthPlace.setBirthPlace(it.toString(), vMBirthPlace.getBirthCountry(), "");
        return Unit.INSTANCE;
    }

    private final void onBottomSheetDismissed() {
        this.itemView.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.BirthPlaceComponent$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                BirthPlaceComponent.onBottomSheetDismissed$lambda$11(BirthPlaceComponent.this);
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBottomSheetDismissed$lambda$11(BirthPlaceComponent birthPlaceComponent) {
        if (birthPlaceComponent.mTownInput.getVisibility() == 0) {
            birthPlaceComponent.mTownInput.showKeyboard(0L);
        } else {
            CommonUtils.INSTANCE.closeKeyboard(birthPlaceComponent.itemView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateComponent(VMBirthPlace component) {
        Object obj;
        Country country;
        int i;
        String birthCountry = component.getBirthCountry();
        Pair<Country, ? extends List<Country>> pair = this.countries;
        String str = null;
        if (pair == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countries");
            pair = null;
        }
        Country first = pair.getFirst();
        if (Intrinsics.areEqual(first != null ? first.getCode() : null, birthCountry)) {
            Pair<Country, ? extends List<Country>> pair2 = this.countries;
            if (pair2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countries");
                pair2 = null;
            }
            country = pair2.getFirst();
        } else {
            Pair<Country, ? extends List<Country>> pair3 = this.countries;
            if (pair3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countries");
                pair3 = null;
            }
            Iterator<T> it = pair3.getSecond().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (Intrinsics.areEqual(((Country) obj).getCode(), birthCountry)) {
                        break;
                    }
                }
            }
            country = (Country) obj;
        }
        if (country == null) {
            Pair<Country, ? extends List<Country>> pair4 = this.countries;
            if (pair4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countries");
                pair4 = null;
            }
            country = pair4.getFirst();
            component.setBirthPlace("", country != null ? country.getCode() : null, "");
        }
        String birthTown = component.getBirthTown();
        this.mCountry.setText(country != null ? country.getName() : null);
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = this.mCountry;
        if (country != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            i = getReadableAddress.getFlag(country, context);
        } else {
            i = 0;
        }
        cellFormItemSelectionDetailed.setIcon(i);
        if (StringsKt.equals(Platform.IT.getKey(), country != null ? country.getCode() : null, true)) {
            this.mTownInput.setVisibility(8);
            this.mTownPicker.setText((birthTown == null || birthTown.length() <= 0) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17634getWizardCommonPickerTitleJxLJQgU(), new MfSParam[0]) : birthTown);
            CellFormItemSelectionDetailed cellFormItemSelectionDetailed2 = this.mTownPicker;
            if (birthTown != null && birthTown.length() > 0) {
                str = component.getBirthProvince();
            }
            cellFormItemSelectionDetailed2.setFooter(str);
            this.mTownPicker.setVisibility(0);
            return;
        }
        this.mTownPicker.setVisibility(8);
        this.mTownInput.setText(birthTown);
        this.mTownInput.setVisibility(0);
    }
}
