package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.sections.wizard.pages.MultiComponentPage;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDate;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.CellFormItemInputPhone;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.InputTextField;
import com.moneyfarm.ui.SelectionDetailedViewContent;
import com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* compiled from: AbsComponent.kt */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\u000e\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020(J\u000e\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020)J\u0010\u0010*\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u0004H\u0002J,\u0010&\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001200J,\u0010&\u001a\u00020\u00122\u0006\u00102\u001a\u0002032\b\u0010-\u001a\u0004\u0018\u00010.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001200J1\u0010&\u001a\u00020\u00122\u0006\u00102\u001a\u0002042\b\u0010-\u001a\u0004\u0018\u0001052\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001200¢\u0006\u0002\u00106J6\u0010&\u001a\u00020\u00122\u0006\u00102\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010.2\b\u00109\u001a\u0004\u0018\u00010.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001200J*\u0010:\u001a\u00020\u00122\u0006\u00102\u001a\u0002032\u0006\u0010;\u001a\u00020<2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001200J&\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010.H\u0004J\u0010\u0010C\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u0017H\u0016J\b\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u00020FH\u0016J\b\u0010H\u001a\u00020\u0012H\u0016J\u001a\u0010I\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\f2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\u0010\u0010M\u001a\u00020\u00122\u0006\u0010N\u001a\u00020FH\u0016J\u0018\u0010O\u001a\u00020\u00122\u0010\b\u0002\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001dR\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPage$DependencyObserver;", "view", "Landroid/view/View;", "parent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/View;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "getParent", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "mForcedPosition", "", "getMForcedPosition", "()I", "setMForcedPosition", "(I)V", "forcePosition", "", "position", "adapterPosition", "itemView", "mComponent", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "getMComponent", "()Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setMComponent", "(Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;)V", "mLazyValidationFunction", "Lkotlin/Function0;", "componentScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "getComponentScope", "()Landroidx/lifecycle/LifecycleCoroutineScope;", "componentScope$delegate", "Lkotlin/Lazy;", "mTimer", "Landroid/os/CountDownTimer;", "setup", "header", "Lcom/moneyfarm/ui/HeaderSimple;", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "setupHeader", "field", "Lcom/moneyfarm/ui/InputTextField;", "currentValue", "", "onTextChanged", "Lkotlin/Function1;", "", "cell", "Lcom/moneyfarm/ui/CellFormItemInputText;", "Lcom/moneyfarm/ui/CellFormItemInputAmount;", "", "(Lcom/moneyfarm/ui/CellFormItemInputAmount;Ljava/lang/Double;Lkotlin/jvm/functions/Function1;)V", "Lcom/moneyfarm/ui/CellFormItemInputPhone;", "countryPrefix", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "setupDate", "platform", "Lcom/moneyfarm/data/enum/Platform;", "createDetailContentRow", "Lcom/moneyfarm/ui/SelectionDetailedViewContent;", "context", "Landroid/content/Context;", "title", "text", "setupComponent", "component", "singleComponentModeEnabled", "", "showActionInSingleComponentMode", "onLazyValidation", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "onRequestPermissionResult", "isGranted", "lazyValidation", "lazyValidationFunction", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsComponent extends RecyclerView.ViewHolder implements MultiComponentPage.DependencyObserver {
    public static final long COUNT_DOWN_INTERVAL = 1000;

    /* renamed from: componentScope$delegate, reason: from kotlin metadata */
    private final Lazy componentScope;
    private VMComponent mComponent;
    private int mForcedPosition;
    private Function0<Unit> mLazyValidationFunction;
    private final CountDownTimer mTimer;
    private final MultiComponentPageDelegate parent;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupComponent$lambda$19() {
        return true;
    }

    public void onActivityResult(int resultCode, Intent data) {
    }

    public void onLazyValidation() {
    }

    public void onRequestPermissionResult(boolean isGranted) {
    }

    public boolean showActionInSingleComponentMode() {
        return true;
    }

    public boolean singleComponentModeEnabled() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MultiComponentPageDelegate getParent() {
        return this.parent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsComponent(View view, MultiComponentPageDelegate parent) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        this.mForcedPosition = -1;
        this.componentScope = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LifecycleCoroutineScope componentScope_delegate$lambda$0;
                componentScope_delegate$lambda$0 = AbsComponent.componentScope_delegate$lambda$0(AbsComponent.this);
                return componentScope_delegate$lambda$0;
            }
        });
        this.mTimer = new CountDownTimer() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$mTimer$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1000L, 1000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Function0 function0;
                AbsComponent.this.onLazyValidation();
                function0 = AbsComponent.this.mLazyValidationFunction;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
    }

    /* compiled from: AbsComponent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/AbsComponent$Companion;", "", "<init>", "()V", "COUNT_DOWN_INTERVAL", "", "getCOUNT_DOWN_INTERVAL$annotations", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getCOUNT_DOWN_INTERVAL$annotations() {
        }

        private Companion() {
        }
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
    public int getMForcedPosition() {
        return this.mForcedPosition;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
    public void setMForcedPosition(int i) {
        this.mForcedPosition = i;
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
    public void forcePosition(int position) {
        setMForcedPosition(position);
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
    public int adapterPosition() {
        return getBindingAdapterPosition() != -1 ? getBindingAdapterPosition() : getMForcedPosition();
    }

    @Override // com.moneyfarm.sections.wizard.pages.MultiComponentPage.DependencyObserver
    public View itemView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final VMComponent getMComponent() {
        return this.mComponent;
    }

    protected final void setMComponent(VMComponent vMComponent) {
        this.mComponent = vMComponent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleCoroutineScope componentScope_delegate$lambda$0(AbsComponent absComponent) {
        FragmentActivity pageActivity = absComponent.parent.getPageActivity();
        if (pageActivity != null) {
            return LifecycleOwnerKt.getLifecycleScope(pageActivity);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final LifecycleCoroutineScope getComponentScope() {
        return (LifecycleCoroutineScope) this.componentScope.getValue();
    }

    public final void setup(HeaderSimple header) {
        Intrinsics.checkNotNullParameter(header, "header");
        setupHeader(header);
    }

    public final void setup(HeaderSimpleMarkdown header) {
        Intrinsics.checkNotNullParameter(header, "header");
        setupHeader(header);
    }

    private final void setupHeader(View header) {
        header.setId(R.id.wizard_header_component);
        int i = R.dimen.CommonMargin16;
        int i2 = R.dimen.CommonMargin12;
        int i3 = R.dimen.CommonMargin16;
        int i4 = this.parent.singleComponentMode() ? R.dimen.CommonMargin24 : R.dimen.CommonMargin8;
        HeaderSimple headerSimple = header instanceof HeaderSimple ? (HeaderSimple) header : null;
        if (headerSimple != null) {
            headerSimple.setPaddingRes(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        HeaderSimpleMarkdown headerSimpleMarkdown = header instanceof HeaderSimpleMarkdown ? (HeaderSimpleMarkdown) header : null;
        if (headerSimpleMarkdown != null) {
            headerSimpleMarkdown.setPaddingRes(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
    }

    public final void setup(InputTextField field, String currentValue, final Function1<? super CharSequence, Unit> onTextChanged) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        field.setOnTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit unit;
                unit = AbsComponent.setup$lambda$1(Function1.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return unit;
            }
        });
        if (Intrinsics.areEqual(currentValue, field.getText().toString())) {
            return;
        }
        field.setText(currentValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$1(Function1 function1, CharSequence text, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(text, "text");
        function1.invoke(text);
        return Unit.INSTANCE;
    }

    public final void setup(CellFormItemInputText cell, String currentValue, final Function1<? super CharSequence, Unit> onTextChanged) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        cell.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit unit;
                unit = AbsComponent.setup$lambda$2(Function1.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return unit;
            }
        });
        if (Intrinsics.areEqual(currentValue, cell.getText().toString())) {
            return;
        }
        cell.setText(currentValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$2(Function1 function1, CharSequence text, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(text, "text");
        function1.invoke(text);
        return Unit.INSTANCE;
    }

    public final void setup(CellFormItemInputAmount cell, Double currentValue, final Function1<? super CharSequence, Unit> onTextChanged) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        cell.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit unit;
                unit = AbsComponent.setup$lambda$3(Function1.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return unit;
            }
        });
        if (currentValue == null) {
            cell.setText(null);
        } else if (Intrinsics.areEqual(currentValue, 0.0d) || !Intrinsics.areEqual(currentValue, cell.getValue().doubleValue())) {
            BigDecimal valueOf = BigDecimal.valueOf(currentValue.doubleValue());
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            cell.setValue(valueOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$3(Function1 function1, CharSequence text, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(text, "text");
        function1.invoke(text);
        return Unit.INSTANCE;
    }

    public final void setup(CellFormItemInputPhone cell, String countryPrefix, String phoneNumber, final Function1<? super CharSequence, Unit> onTextChanged) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        cell.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = AbsComponent.setup$lambda$4(Function1.this, (Editable) obj);
                return unit;
            }
        });
        cell.setPrefixText(countryPrefix);
        cell.setNumberText(phoneNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$4(Function1 function1, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.INSTANCE;
    }

    private static final CharSequence setupDate$validate(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        List split$default = StringsKt.split$default(charSequence, new String[]{DomExceptionUtils.SEPARATOR}, false, 0, 6, (Object) null);
        Object orNull = CollectionsKt.getOrNull(split$default, 0);
        Object orNull2 = CollectionsKt.getOrNull(split$default, 1);
        CharSequence charSequence2 = (CharSequence) orNull;
        if (charSequence2 != null) {
            char first = StringsKt.first(charSequence2);
            if (new CharRange('4', '9').contains(first)) {
                return StringsKt.replaceRange(charSequence, new IntRange(0, 1), ServerSentEventsService.DEFAULT_LAST_EVENT_ID + first);
            }
        }
        CharSequence charSequence3 = (CharSequence) orNull2;
        if (charSequence3 != null) {
            char first2 = StringsKt.first(charSequence3);
            if (new CharRange('2', '9').contains(first2)) {
                return StringsKt.replaceRange(charSequence, new IntRange(3, 4), ServerSentEventsService.DEFAULT_LAST_EVENT_ID + first2);
            }
        }
        return null;
    }

    public final void setupDate(final CellFormItemInputText cell, Platform platform, final Function1<? super CharSequence, Unit> onTextChanged) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        final String dateFormat = VMDate.INSTANCE.dateFormat(platform);
        cell.enableClearInput(true);
        EditText input = cell.getInput();
        input.setInputType(2);
        input.setCursorVisible(false);
        cell.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsComponent.setupDate$lambda$9(CellFormItemInputText.this, view);
            }
        });
        cell.setText(dateFormat);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        cell.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit unit;
                unit = AbsComponent.setupDate$lambda$16(CellFormItemInputText.this, dateFormat, objectRef, onTextChanged, this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDate$lambda$9(CellFormItemInputText cellFormItemInputText, View view) {
        cellFormItemInputText.showKeyboard(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.String] */
    public static final Unit setupDate$lambda$16(CellFormItemInputText cellFormItemInputText, String str, Ref.ObjectRef objectRef, Function1 function1, AbsComponent absComponent, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        cellFormItemInputText.setAssistiveText(null);
        int i4 = 0;
        cellFormItemInputText.setError(false);
        if (charSequence.length() == 0) {
            cellFormItemInputText.setText(str);
        } else {
            int i5 = -1;
            if (charSequence.length() > str.length()) {
                CharSequence removeRange = StringsKt.removeRange(charSequence, i, i + 1);
                char charAt = charSequence.charAt(i);
                int length = removeRange.length();
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    if (Character.isLetter(removeRange.charAt(i4))) {
                        i5 = i4;
                        break;
                    }
                    i4++;
                }
                if (i5 >= 0) {
                    cellFormItemInputText.setText(StringsKt.replaceRange(removeRange, i5, i5 + 1, String.valueOf(charAt)));
                } else {
                    cellFormItemInputText.setText(removeRange);
                }
            } else if (charSequence.length() >= str.length()) {
                CharSequence charSequence2 = setupDate$validate(charSequence);
                if (charSequence2 != null) {
                    cellFormItemInputText.setText(charSequence2);
                } else {
                    function1.invoke(charSequence);
                }
            } else {
                CharSequence charSequence3 = (CharSequence) objectRef.element;
                int length2 = charSequence3.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i6 = length2 - 1;
                        if (Character.isDigit(charSequence3.charAt(length2))) {
                            break;
                        }
                        if (i6 < 0) {
                            break;
                        }
                        length2 = i6;
                    }
                }
                length2 = -1;
                if (length2 >= 0) {
                    CharSequence charSequence4 = (CharSequence) objectRef.element;
                    int length3 = charSequence4.length() - 1;
                    if (length3 >= 0) {
                        while (true) {
                            int i7 = length3 - 1;
                            if (Character.isLetter(charSequence4.charAt(length3))) {
                                i5 = length3;
                                break;
                            }
                            if (i7 < 0) {
                                break;
                            }
                            length3 = i7;
                        }
                    }
                    if (i5 < 0) {
                        str = StringsKt.replaceRange((CharSequence) str, 0, length2, (CharSequence) charSequence.toString()).toString();
                        cellFormItemInputText.setText(str);
                    }
                }
                if (length2 >= 0) {
                    str = StringsKt.replaceRange((CharSequence) str, 0, length2, (CharSequence) ((CharSequence) objectRef.element).subSequence(0, length2).toString()).toString();
                }
                cellFormItemInputText.setText(str);
            }
        }
        objectRef.element = cellFormItemInputText.getText().toString();
        lazyValidation$default(absComponent, null, 1, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ SelectionDetailedViewContent createDetailContentRow$default(AbsComponent absComponent, Context context, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDetailContentRow");
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return absComponent.createDetailContentRow(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SelectionDetailedViewContent createDetailContentRow(Context context, String title, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        SelectionDetailedViewContent selectionDetailedViewContent = new SelectionDetailedViewContent(context, null, 0, 6, null);
        isNotAttached.infoboxStyle(selectionDetailedViewContent);
        SelectionDetailedViewContent.setHeader$default(selectionDetailedViewContent, title, false, 2, null);
        selectionDetailedViewContent.setText(text);
        return selectionDetailedViewContent;
    }

    public void setupComponent(final VMComponent component) {
        Function0<Boolean> initValidator;
        Intrinsics.checkNotNullParameter(component, "component");
        this.mComponent = component;
        if (MultiComponentPage.INSTANCE.checkDependencies(this.parent, component.getDependsOn(), this, new Function0() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = AbsComponent.setupComponent$lambda$18(VMComponent.this);
                return unit;
            }
        })) {
            initValidator = new Function0() { // from class: com.moneyfarm.sections.wizard.components.AbsComponent$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean z;
                    z = AbsComponent.setupComponent$lambda$19();
                    return Boolean.valueOf(z);
                }
            };
        } else {
            initValidator = component.initValidator();
        }
        component.setValidator(initValidator);
        this.parent.checkContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$18(VMComponent vMComponent) {
        vMComponent.onClearStorage();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lazyValidation$default(AbsComponent absComponent, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lazyValidation");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        absComponent.lazyValidation(function0);
    }

    public final void lazyValidation(Function0<Unit> lazyValidationFunction) {
        this.mLazyValidationFunction = lazyValidationFunction;
        this.mTimer.cancel();
        this.mTimer.start();
    }
}
