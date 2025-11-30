package com.moneyfarm.ui.compose;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import defpackage.getReadableAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputPhone.kt */
@Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0015\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0016¢\u0006\u0002\u0010\u0006R&\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"com/moneyfarm/ui/compose/InputPhoneKt$getItems$2$1$1", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "searchChunks", "", "", "getSearchChunks", "()[Ljava/lang/CharSequence;", "setSearchChunks", "([Ljava/lang/CharSequence;)V", "[Ljava/lang/CharSequence;", "getText", "getIcon", "", "showChevronDown", "", "onClick", "Lkotlin/Function0;", "", "searchIn", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InputPhoneKt$getItems$2$1$1 implements FormCellSelectionDetailed {
    final /* synthetic */ Context $context;
    final /* synthetic */ Country $it;
    final /* synthetic */ Function2<Context, Country, Unit> $onItemClick;
    private CharSequence[] searchChunks;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronDown() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public InputPhoneKt$getItems$2$1$1(Country country, Context context, Function2<? super Context, ? super Country, Unit> function2) {
        this.$it = country;
        this.$context = context;
        this.$onItemClick = function2;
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
    public CharSequence getFooter() {
        return super.getFooter();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getHeader() {
        return super.getHeader();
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
        final Function2<Context, Country, Unit> function2 = this.$onItemClick;
        final Context context = this.$context;
        final Country country = this.$it;
        return new Function0() { // from class: com.moneyfarm.ui.compose.InputPhoneKt$getItems$2$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$0;
                onClick$lambda$0 = InputPhoneKt$getItems$2$1$1.onClick$lambda$0(Function2.this, context, country);
                return onClick$lambda$0;
            }
        };
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showCheckbox() {
        return super.showCheckbox();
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

    public final CharSequence[] getSearchChunks() {
        return this.searchChunks;
    }

    public final void setSearchChunks(CharSequence[] charSequenceArr) {
        this.searchChunks = charSequenceArr;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getText() {
        return this.$it.getPhonePrefixLabel();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public int getIcon() {
        return getReadableAddress.getFlag(this.$it, this.$context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$0(Function2 function2, Context context, Country country) {
        function2.invoke(context, country);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public CharSequence[] searchIn() {
        ArrayList arrayList;
        if (this.searchChunks == null) {
            List<String> phonePrefixes = this.$it.getPhonePrefixes();
            if (phonePrefixes == null || (arrayList = CollectionsKt.toMutableList((Collection) phonePrefixes)) == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(this.$it.getNormalizedLowercaseName());
            this.searchChunks = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        }
        CharSequence[] charSequenceArr = this.searchChunks;
        Intrinsics.checkNotNull(charSequenceArr);
        return charSequenceArr;
    }
}
