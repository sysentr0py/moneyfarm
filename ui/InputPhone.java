package com.moneyfarm.ui;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.databinding.UiComponentInputPhoneBinding;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import defpackage.getReadableAddress;
import io.sentry.Session;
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
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: InputPhone.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0000H\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001d\u001a\u00020\u0019J\u0010\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001f\u001a\u00020\u0019J\u0010\u0010 \u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019J+\u0010!\u001a\u00020\u001b2#\u0010\"\u001a\u001f\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001b\u0018\u00010#J\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)J\u0012\u0010*\u001a\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\u000e\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020)R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/moneyfarm/ui/InputPhone;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onGetFragment", "Landroidx/fragment/app/Fragment;", "mPrefix", "Lcom/moneyfarm/ui/SelectionDetailedView;", "mNumber", "Lcom/moneyfarm/ui/InputTextField;", "getItems", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "inputPhone", "getInput", "Landroid/widget/EditText;", "getPrefixText", "", "setPrefixText", "", "text", "getNumberText", "setNumberText", "getText", "setText", "afterTextChanged", "callback", "Lkotlin/Function1;", "Landroid/text/Editable;", "Lkotlin/ParameterName;", "name", "editable", "elevate", "", "onItemClick", "item", "Lcom/moneyfarm/data/legacy/Country;", "setError", "error", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class InputPhone extends FrameLayout {
    public static final int $stable = 8;
    private final InputTextField mNumber;
    private final SelectionDetailedView mPrefix;

    public abstract Fragment onGetFragment();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPhone(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentInputPhoneBinding inflate = UiComponentInputPhoneBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        SelectionDetailedView prefix = inflate.prefix;
        Intrinsics.checkNotNullExpressionValue(prefix, "prefix");
        this.mPrefix = prefix;
        InputTextField number = inflate.number;
        Intrinsics.checkNotNullExpressionValue(number, "number");
        this.mNumber = number;
        number.getInput().setInputType(3);
        prefix.showChevron(true);
        prefix.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.InputPhone$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputPhone._init_$lambda$1(InputPhone.this, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPhone(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentInputPhoneBinding inflate = UiComponentInputPhoneBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        SelectionDetailedView prefix = inflate.prefix;
        Intrinsics.checkNotNullExpressionValue(prefix, "prefix");
        this.mPrefix = prefix;
        InputTextField number = inflate.number;
        Intrinsics.checkNotNullExpressionValue(number, "number");
        this.mNumber = number;
        number.getInput().setInputType(3);
        prefix.showChevron(true);
        prefix.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.InputPhone$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputPhone._init_$lambda$1(InputPhone.this, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPhone(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentInputPhoneBinding inflate = UiComponentInputPhoneBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        SelectionDetailedView prefix = inflate.prefix;
        Intrinsics.checkNotNullExpressionValue(prefix, "prefix");
        this.mPrefix = prefix;
        InputTextField number = inflate.number;
        Intrinsics.checkNotNullExpressionValue(number, "number");
        this.mNumber = number;
        number.getInput().setInputType(3);
        prefix.showChevron(true);
        prefix.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.InputPhone$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputPhone._init_$lambda$1(InputPhone.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(InputPhone inputPhone, View view) {
        CommonUtils.INSTANCE.closeKeyboard(inputPhone.mNumber);
        Fragment onGetFragment = inputPhone.onGetFragment();
        if (onGetFragment != null) {
            BottomSheetSearchDialog bottomSheetSearchDialog = new BottomSheetSearchDialog();
            FragmentManager childFragmentManager = onGetFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            BottomSheetSearchDialog.show$default(bottomSheetSearchDialog, childFragmentManager, onGetFragment.getView(), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13244getCommonFieldPhonePrefixPickerHintJxLJQgU(), new MfSParam[0]), inputPhone.getItems(inputPhone), new BottomSheetSearchDialog.OnItemSelectedListener() { // from class: com.moneyfarm.ui.InputPhone$1$1$1
                @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.OnItemSelectedListener
                public void onItemClick(BottomSheetSearchDialog dialog, FormCellSelectionDetailed item) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    Intrinsics.checkNotNullParameter(item, "item");
                    dialog.dismiss();
                }
            }, null, 64, null);
        }
    }

    private final List<FormCellSelectionDetailed> getItems(InputPhone inputPhone) {
        ArrayList arrayList = new ArrayList();
        Datamanager.Companion companion = Datamanager.INSTANCE;
        Context context = inputPhone.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair<Country, List<Country>> countries = companion.getCountries(context);
        List<Country> mutableList = CollectionsKt.toMutableList((Collection) countries.getSecond());
        Country first = countries.getFirst();
        if (first != null) {
            mutableList.add(first);
        }
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.moneyfarm.ui.InputPhone$getItems$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Country) t).getNormalizedLowercaseName(), ((Country) t2).getNormalizedLowercaseName());
                }
            });
        }
        for (Country country : mutableList) {
            List<Country> splitByPrefix = country.splitByPrefix();
            if (country.getName().length() != 0 && !splitByPrefix.isEmpty()) {
                Iterator<T> it = splitByPrefix.iterator();
                while (it.hasNext()) {
                    arrayList.add(new InputPhone$getItems$2$1$1((Country) it.next(), inputPhone, this));
                }
            }
        }
        return arrayList;
    }

    public final EditText getInput() {
        return this.mNumber.getInput();
    }

    public final CharSequence getPrefixText() {
        return this.mPrefix.m21244getText();
    }

    public final void setPrefixText(CharSequence text) {
        Object obj;
        Country first;
        List<Country> splitByPrefix;
        SelectionDetailedView.setText$default(this.mPrefix, text, null, null, 6, null);
        Datamanager.Companion companion = Datamanager.INSTANCE;
        Context context = this.mPrefix.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair<Country, List<Country>> countries = companion.getCountries(context);
        List mutableList = CollectionsKt.toMutableList((Collection) countries.getSecond());
        if (countries.getFirst() != null) {
            Country first2 = countries.getFirst();
            Intrinsics.checkNotNull(first2);
            mutableList.add(first2);
        }
        Iterator it = mutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            List<String> phonePrefixes = ((Country) obj).getPhonePrefixes();
            if (phonePrefixes != null && CollectionsKt.contains(phonePrefixes, text)) {
                break;
            }
        }
        Country country = (Country) obj;
        if (country == null || (splitByPrefix = country.splitByPrefix()) == null || (first = (Country) CollectionsKt.first((List) splitByPrefix)) == null) {
            first = countries.getFirst();
        }
        if (first != null) {
            onItemClick(first);
        }
    }

    public final CharSequence getNumberText() {
        return this.mNumber.getText();
    }

    public final void setNumberText(CharSequence text) {
        setText(text);
    }

    public final CharSequence getText() {
        return ((Object) this.mPrefix.m21244getText()) + StringUtils.SPACE + ((Object) this.mNumber.getText());
    }

    public final void setText(CharSequence text) {
        this.mNumber.setText(text);
    }

    public final void afterTextChanged(Function1<? super Editable, Unit> callback) {
        this.mNumber.setAfterTextChanged(callback);
    }

    public final void elevate(boolean elevate) {
        this.mPrefix.elevate(elevate);
        this.mNumber.elevate(elevate);
        ViewGroup.LayoutParams layoutParams = this.mPrefix.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = this.mPrefix.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = this.mPrefix.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        }
        this.mPrefix.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.mNumber.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = this.mNumber.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.bottomMargin = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = this.mNumber.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        }
        this.mNumber.setLayoutParams(marginLayoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemClick(Country item) {
        List<Country> splitByPrefix;
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (item == null) {
            Country first = Datamanager.INSTANCE.getCountries(context).getFirst();
            item = (first == null || (splitByPrefix = first.splitByPrefix()) == null) ? null : (Country) CollectionsKt.first((List) splitByPrefix);
            if (item == null) {
                return;
            }
        }
        SelectionBaseView.setIcon$default(this.mPrefix, getReadableAddress.getFlag(item, context), null, 2, null);
        SelectionDetailedView selectionDetailedView = this.mPrefix;
        List<String> phonePrefixes = item.getPhonePrefixes();
        SelectionDetailedView.setText$default(selectionDetailedView, phonePrefixes != null ? (String) CollectionsKt.getOrNull(phonePrefixes, 0) : null, null, null, 6, null);
        Function1<Editable, Unit> afterTextChanged = this.mNumber.getAfterTextChanged();
        if (afterTextChanged != null) {
            afterTextChanged.invoke(this.mNumber.getText());
        }
        this.mPrefix.getContent().requestLayout();
    }

    public final void setError(boolean error) {
        this.mNumber.setError(error);
    }
}
