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
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.legacy.Nationality;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMCitizenships;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import defpackage.getReadableAddress;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* compiled from: CitizenshipsComponent.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001fH\u0002J*\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00072\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010#H\u0002J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0002J.\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010\u001c\u001a\u00020\u001f2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010(2\u0006\u0010%\u001a\u00020&H\u0002J\u0018\u0010,\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020+H\u0002J\u0018\u0010.\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020&H\u0002J\u0010\u0010/\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001fH\u0002J\u0010\u00100\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001fH\u0002J\u0010\u00101\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001fH\u0002J\b\u00102\u001a\u00020\u001bH\u0002J\b\u00103\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00130\rj\b\u0012\u0004\u0012\u00020\u0013`\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/CitizenshipsComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/core/Datamanager;)V", "mSelectedCountries", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mCells", "Lcom/moneyfarm/ui/CellFormItem;", "mIDCells", "", "Lcom/moneyfarm/ui/CellFormItemInputText;", "mBtnAdd", "Lcom/moneyfarm/ds/components/LinkSimple;", "mBtnRemove", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "updateComponent", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMCitizenships;", "loadCountries", "parent", "onComplete", "Lkotlin/Function0;", "pickCountry", "replaceLast", "", "getItems", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "items", "Lcom/moneyfarm/data/legacy/Nationality;", "onItemClick", MediaCallbackResultReceiver.KEY_COUNTRY, "removeLast", "addEmptyItem", "addBtnAdd", "addBtnRemove", "removeBtnAdd", "removeBtnRemove", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CitizenshipsComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private final Datamanager datamanager;
    private LinkSimple mBtnAdd;
    private LinkSimple mBtnRemove;
    private ArrayList<CellFormItem> mCells;
    private final HeaderSimple mHeader;
    private Map<String, CellFormItemInputText> mIDCells;
    private final ArrayList<String> mSelectedCountries;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ CitizenshipsComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, Datamanager datamanager, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public CitizenshipsComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, Datamanager datamanager) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.datamanager = datamanager;
        this.mSelectedCountries = new ArrayList<>();
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeader = headerSimple;
        this.mCells = new ArrayList<>();
        this.mIDCells = new LinkedHashMap();
        this.itemView.setId(R.id.wizard_citizenships_component);
        setup(headerSimple);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMCitizenships) {
            updateComponent((VMCitizenships) component);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateComponent(final VMCitizenships component) {
        CellFormItemInputText cellFormItemInputText;
        if (component.getCountries() == null) {
            loadCountries(component, getParent(), new Function0() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updateComponent$lambda$0;
                    updateComponent$lambda$0 = CitizenshipsComponent.updateComponent$lambda$0(CitizenshipsComponent.this, component);
                    return updateComponent$lambda$0;
                }
            });
            return;
        }
        List<Map<String, Object>> citizenships = component.getCitizenships();
        if (citizenships == null || citizenships.isEmpty()) {
            Pair<Nationality, List<Nationality>> countries = component.getCountries();
            Nationality first = countries != null ? countries.getFirst() : null;
            if (first != null) {
                onItemClick(component, first);
                return;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.binding.contentWrapper.removeAllViews();
        this.binding.contentWrapper.addView(this.mHeader);
        HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
        this.mCells.clear();
        this.mIDCells.clear();
        this.mSelectedCountries.clear();
        component.clearCountries();
        List<Map<String, Object>> citizenships2 = component.getCitizenships();
        if (citizenships2 != null) {
            Iterator<T> it = citizenships2.iterator();
            while (it.hasNext()) {
                Object obj = ((Map) it.next()).get(ExifInterface.TAG_RW2_ISO);
                updateComponent$setup(component, this, objectRef, obj instanceof String ? (String) obj : null);
            }
        }
        removeBtnAdd();
        removeBtnRemove();
        if (this.mSelectedCountries.isEmpty()) {
            addEmptyItem(component);
        } else if (this.mSelectedCountries.size() == 1) {
            addBtnAdd(component);
        } else {
            addBtnRemove(component);
            addBtnAdd(component);
        }
        int size = this.mCells.size();
        int i = 0;
        while (i < size) {
            CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, this.mCells.get(i).getContent().getContent(), i == CollectionsKt.getLastIndex(this.mCells), false, 4, (Object) null);
            i++;
        }
        getParent().setIdentifierObserver(component.getId(), new Function4() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                Unit updateComponent$lambda$7;
                updateComponent$lambda$7 = CitizenshipsComponent.updateComponent$lambda$7(CitizenshipsComponent.this, (EditText) obj2, (String) obj3, (String) obj4, (String) obj5);
                return updateComponent$lambda$7;
            }
        });
        if (!getParent().singleComponentMode() || (cellFormItemInputText = (CellFormItemInputText) objectRef.element) == null) {
            return;
        }
        CellFormItem.showKeyboard$default(cellFormItemInputText, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$lambda$0(CitizenshipsComponent citizenshipsComponent, VMCitizenships vMCitizenships) {
        citizenshipsComponent.updateComponent(vMCitizenships);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.moneyfarm.ui.CellFormItemInputText, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    private static final void updateComponent$setup(final VMCitizenships vMCitizenships, final CitizenshipsComponent citizenshipsComponent, Ref.ObjectRef<CellFormItemInputText> objectRef, String str) {
        List<Nationality> second;
        Nationality nationality;
        Nationality nationality2;
        final Nationality nationality3;
        Nationality.Identifier identifier;
        final CellFormItemInputText cellFormItemInputText;
        final Nationality.Identifier identifier2;
        Nationality first;
        Pair<Nationality, List<Nationality>> countries = vMCitizenships.getCountries();
        if (Intrinsics.areEqual((countries == null || (first = countries.getFirst()) == null) ? null : first.getIso(), str)) {
            Pair<Nationality, List<Nationality>> countries2 = vMCitizenships.getCountries();
            if (countries2 != null) {
                nationality2 = countries2.getFirst();
                nationality3 = nationality2;
            }
            nationality3 = null;
        } else {
            Pair<Nationality, List<Nationality>> countries3 = vMCitizenships.getCountries();
            if (countries3 != null && (second = countries3.getSecond()) != null) {
                Iterator it = second.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        nationality = 0;
                        break;
                    } else {
                        nationality = it.next();
                        if (Intrinsics.areEqual(((Nationality) nationality).getIso(), str)) {
                            break;
                        }
                    }
                }
                nationality2 = nationality;
                nationality3 = nationality2;
            }
            nationality3 = null;
        }
        if (nationality3 == null) {
            return;
        }
        vMCitizenships.addCountry(nationality3);
        Context context = citizenshipsComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context);
        citizenshipsComponent.binding.contentWrapper.addView(cellFormItemSelectionDetailed);
        cellFormItemSelectionDetailed.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17648getWizardComponentCitizenshipsCitizenshipJxLJQgU(), new MfSParam[0]));
        citizenshipsComponent.mCells.add(cellFormItemSelectionDetailed);
        cellFormItemSelectionDetailed.showChevron(true);
        cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CitizenshipsComponent.this.pickCountry(vMCitizenships, true);
            }
        });
        cellFormItemSelectionDetailed.setText(getReadableAddress.getLabel(nationality3));
        Context context2 = cellFormItemSelectionDetailed.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        cellFormItemSelectionDetailed.setIcon(getReadableAddress.getFlag(nationality3, context2));
        ArrayList<String> arrayList = citizenshipsComponent.mSelectedCountries;
        String iso = nationality3.getIso();
        if (iso == null) {
            iso = "";
        }
        arrayList.add(iso);
        Nationality.Identifier[] identifiers = nationality3.getIdentifiers();
        if (identifiers == null || (identifier = (Nationality.Identifier) ArraysKt.firstOrNull(identifiers)) == null) {
            return;
        }
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed, true, false, false, 6, null);
        Context context3 = citizenshipsComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ?? cellFormItemInputText2 = new CellFormItemInputText(context3);
        objectRef.element = cellFormItemInputText2;
        CellFormItem.collapseBottomIfEmpty$default((CellFormItem) cellFormItemInputText2, true, false, false, 6, null);
        citizenshipsComponent.binding.contentWrapper.addView((View) cellFormItemInputText2);
        cellFormItemInputText2.setLabelText(getReadableAddress.getLabel(identifier));
        citizenshipsComponent.mIDCells.put(nationality3.getIso() + "_" + identifier.getType(), cellFormItemInputText2);
        cellFormItemInputText2.getInput().setInputType(4096);
        cellFormItemInputText2.setEditorActionNext(null);
        String identifier3 = vMCitizenships.getIdentifier(true, nationality3.getIso(), identifier.getType());
        if (vMCitizenships.getManager().isTaxCountryIdentifier(nationality3.getIso(), identifier.getType()) || nationality3.getIsIdentifierRequired() || !(identifier3 == null || Intrinsics.areEqual(identifier3, Nationality.Identifier.NOT_PROVIDED))) {
            cellFormItemInputText = cellFormItemInputText2;
            identifier2 = identifier;
        } else {
            Context context4 = citizenshipsComponent.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            final CellFormItemSelectionDetailed cellFormItemSelectionDetailed2 = new CellFormItemSelectionDetailed(context4);
            citizenshipsComponent.binding.contentWrapper.addView(cellFormItemSelectionDetailed2);
            cellFormItemSelectionDetailed2.collapseTopIfEmpty(true);
            cellFormItemSelectionDetailed2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17650getWizardComponentCitizenshipsSkipIdentifierJxLJQgU(), new MfSParam[0]));
            CellFormItemSelectionDetailed.showCheckbox$default(cellFormItemSelectionDetailed2, Intrinsics.areEqual(identifier3, Nationality.Identifier.NOT_PROVIDED), false, 2, null);
            cellFormItemInputText2.enable(true ^ cellFormItemSelectionDetailed2.isChecked());
            cellFormItemInputText = cellFormItemInputText2;
            identifier2 = identifier;
            cellFormItemSelectionDetailed2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CitizenshipsComponent.updateComponent$setup$lambda$3(CellFormItemSelectionDetailed.this, cellFormItemInputText, identifier2, citizenshipsComponent, nationality3, view);
                }
            });
        }
        cellFormItemInputText.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit updateComponent$setup$lambda$5;
                updateComponent$setup$lambda$5 = CitizenshipsComponent.updateComponent$setup$lambda$5(CellFormItemInputText.this, identifier2, citizenshipsComponent, nationality3, (Editable) obj);
                return updateComponent$setup$lambda$5;
            }
        });
        if (Intrinsics.areEqual(identifier3, Nationality.Identifier.NOT_PROVIDED)) {
            return;
        }
        cellFormItemInputText.setText(identifier3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateComponent$setup$lambda$3(CellFormItemSelectionDetailed cellFormItemSelectionDetailed, CellFormItemInputText cellFormItemInputText, Nationality.Identifier identifier, CitizenshipsComponent citizenshipsComponent, Nationality nationality, View view) {
        CellFormItemSelectionDetailed.showCheckbox$default(cellFormItemSelectionDetailed, !cellFormItemSelectionDetailed.isChecked(), false, 2, null);
        cellFormItemInputText.enable(!cellFormItemSelectionDetailed.isChecked());
        cellFormItemInputText.setText(null);
        if (cellFormItemSelectionDetailed.isChecked()) {
            identifier.setValue(Nationality.Identifier.NOT_PROVIDED);
        } else {
            identifier.setValue(null);
        }
        citizenshipsComponent.getParent().setIdentifierSync(cellFormItemInputText.getInput(), true, nationality.getIso(), identifier.getType(), identifier.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$setup$lambda$5(final CellFormItemInputText cellFormItemInputText, Nationality.Identifier identifier, CitizenshipsComponent citizenshipsComponent, Nationality nationality, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cellFormItemInputText.setError(false);
        identifier.setValue(StringsKt.isBlank(it) ? null : StringsKt.trim((CharSequence) it.toString()).toString());
        citizenshipsComponent.getParent().setIdentifierSync(cellFormItemInputText.getInput(), true, nationality.getIso(), identifier.getType(), identifier.getValue());
        String value = identifier.getValue();
        if (value != null && value.length() > 0 && !identifier.isValid()) {
            citizenshipsComponent.lazyValidation(new Function0() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit updateComponent$setup$lambda$5$lambda$4;
                    updateComponent$setup$lambda$5$lambda$4 = CitizenshipsComponent.updateComponent$setup$lambda$5$lambda$4(CellFormItemInputText.this);
                    return updateComponent$setup$lambda$5$lambda$4;
                }
            });
        } else {
            AbsComponent.lazyValidation$default(citizenshipsComponent, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$setup$lambda$5$lambda$4(CellFormItemInputText cellFormItemInputText) {
        cellFormItemInputText.setError(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateComponent$lambda$7(CitizenshipsComponent citizenshipsComponent, EditText callerEditText, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callerEditText, "callerEditText");
        CellFormItemInputText cellFormItemInputText = citizenshipsComponent.mIDCells.get(str + "_" + str2);
        if (cellFormItemInputText != null && !Intrinsics.areEqual(cellFormItemInputText.getInput(), callerEditText)) {
            if (!Intrinsics.areEqual(str3 == null ? "" : str3, StringsKt.trim((CharSequence) cellFormItemInputText.getText().toString()).toString()) && !Intrinsics.areEqual(str3, Nationality.Identifier.NOT_PROVIDED)) {
                cellFormItemInputText.setText(str3);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loadCountries$default(CitizenshipsComponent citizenshipsComponent, VMCitizenships vMCitizenships, MultiComponentPageDelegate multiComponentPageDelegate, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        citizenshipsComponent.loadCountries(vMCitizenships, multiComponentPageDelegate, function0);
    }

    private final void loadCountries(final VMCitizenships component, final MultiComponentPageDelegate parent, final Function0<Unit> onComplete) {
        parent.setLoading(true);
        this.datamanager.getNationalities(parent.getPageActivity(), new MfClientManager.MFCallback<Pair<? extends Nationality, ? extends List<? extends Nationality>>>() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$loadCountries$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public /* bridge */ /* synthetic */ void onResponse(Pair<? extends Nationality, ? extends List<? extends Nationality>> pair) {
                onResponse2((Pair<Nationality, ? extends List<Nationality>>) pair);
            }

            /* renamed from: onResponse, reason: avoid collision after fix types in other method */
            public void onResponse2(Pair<Nationality, ? extends List<Nationality>> response) {
                MultiComponentPageDelegate.this.setLoading(false);
                component.setCountries(response);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickCountry(VMCitizenships component, boolean replaceLast) {
        List<Nationality> second;
        List<Nationality> mutableList;
        Nationality first;
        Pair<Nationality, List<Nationality>> countries = component.getCountries();
        if (countries == null || (second = countries.getSecond()) == null || (mutableList = CollectionsKt.toMutableList((Collection) second)) == null) {
            return;
        }
        Pair<Nationality, List<Nationality>> countries2 = component.getCountries();
        if (countries2 != null && (first = countries2.getFirst()) != null) {
            mutableList.add(first);
        }
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$pickCountry$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(getReadableAddress.normalizedLowercaseLabel((Nationality) t), getReadableAddress.normalizedLowercaseLabel((Nationality) t2));
                }
            });
        }
        new BottomSheetSearchDialog().show(getParent().getPageFragmentManager(), getParent().getPageFragmentVew(), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17633getWizardCommonPickerSearchHintJxLJQgU(), new MfSParam[0]), getItems(component, mutableList, replaceLast), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$pickCountry$2
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
            public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(item, "item");
                dialog.dismiss();
            }
        }, (r17 & 64) != 0 ? null : null);
    }

    private final List<FormCellSelectionDetailed> getItems(VMCitizenships component, List<Nationality> items, boolean replaceLast) {
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            for (Nationality nationality : items) {
                String label = getReadableAddress.getLabel(nationality);
                if (label != null && label.length() != 0) {
                    arrayList.add(new CitizenshipsComponent$getItems$1$1(nationality, this, replaceLast, component));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemClick(final VMCitizenships component, Nationality country) {
        ArrayList citizenships = component.getCitizenships();
        if (citizenships == null) {
            citizenships = new ArrayList();
        }
        citizenships.add(country.getPutBody(false));
        component.setCitizenships(citizenships);
        this.itemView.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                CitizenshipsComponent.this.updateComponent(component);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeLast(final VMCitizenships component, boolean updateComponent) {
        List<Map<String, Object>> citizenships = component.getCitizenships();
        if (citizenships != null) {
            isNotAttached.removeLast(citizenships, 1);
        }
        component.setCitizenships(citizenships);
        if (updateComponent) {
            this.itemView.post(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CitizenshipsComponent.this.updateComponent(component);
                }
            });
        }
    }

    private final void addEmptyItem(final VMCitizenships component) {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context);
        cellFormItemSelectionDetailed.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17648getWizardComponentCitizenshipsCitizenshipJxLJQgU(), new MfSParam[0]));
        this.binding.contentWrapper.addView(cellFormItemSelectionDetailed);
        cellFormItemSelectionDetailed.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17634getWizardCommonPickerTitleJxLJQgU(), new MfSParam[0]));
        cellFormItemSelectionDetailed.showChevron(true);
        cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CitizenshipsComponent.this.pickCountry(component, false);
            }
        });
    }

    private final void addBtnAdd(final VMCitizenships component) {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinkSimple linkSimple = new LinkSimple(context);
        LinkSimple linkSimple2 = linkSimple;
        this.binding.contentWrapper.addView(linkSimple2);
        isNotAttached.setupPadding(linkSimple2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17647getWizardComponentCitizenshipsAddCitizenshipJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CitizenshipsComponent.this.pickCountry(component, false);
            }
        });
        this.mBtnAdd = linkSimple;
    }

    private final void addBtnRemove(final VMCitizenships component) {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinkSimple linkSimple = new LinkSimple(context);
        LinkSimple linkSimple2 = linkSimple;
        this.binding.contentWrapper.addView(linkSimple2);
        isNotAttached.setupPadding(linkSimple2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17649getWizardComponentCitizenshipsRemoveCitizenshipJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.CitizenshipsComponent$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CitizenshipsComponent.this.removeLast(component, true);
            }
        });
        this.mBtnRemove = linkSimple;
    }

    private final void removeBtnAdd() {
        if (this.mBtnAdd == null) {
            return;
        }
        LinearLayout linearLayout = this.binding.contentWrapper;
        LinkSimple linkSimple = this.mBtnAdd;
        Intrinsics.checkNotNull(linkSimple);
        linearLayout.removeView(linkSimple);
        this.mBtnAdd = null;
    }

    private final void removeBtnRemove() {
        if (this.mBtnRemove == null) {
            return;
        }
        LinearLayout linearLayout = this.binding.contentWrapper;
        LinkSimple linkSimple = this.mBtnRemove;
        Intrinsics.checkNotNull(linkSimple);
        linearLayout.removeView(linkSimple);
        this.mBtnRemove = null;
    }
}
