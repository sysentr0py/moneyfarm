package com.moneyfarm.sections.mfa.fragments.abs;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.ScreenMfaPhoneNumberBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.BottomSheetWrapContentContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputPhone;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: AbsPhoneNumberFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\fH\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0012\u0010\u0011\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0012\u0010\u0013\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0012\u0010\u0015\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0007R\u0012\u0010\u0017\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007R\u0012\u0010\u0019\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007R\u0012\u0010\u001b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0007R\u001a\u0010\u001d\u001a\u00020\u001eX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00062"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPhoneNumberFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "infoBarLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoBarLabel-2ABpdfo", "()Ljava/lang/String;", "Ljava/lang/String;", "phoneNumberLabel", "getPhoneNumberLabel-2ABpdfo", "skipAlertEnabled", "", "getSkipAlertEnabled", "()Z", "headerTitle", "getHeaderTitle-JxLJQgU", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "skipAlertTitle", "getSkipAlertTitle-JxLJQgU", "skipAlertDescription", "getSkipAlertDescription-JxLJQgU", "skipAlertCtaConfirm", "getSkipAlertCtaConfirm-JxLJQgU", "skipAlertCtaCancel", "getSkipAlertCtaCancel-JxLJQgU", "binding", "Lcom/moneyfarm/databinding/ScreenMfaPhoneNumberBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenMfaPhoneNumberBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenMfaPhoneNumberBinding;)V", HintConstants.AUTOFILL_HINT_PHONE, "Lcom/moneyfarm/ui/CellFormItemInputPhone;", "getPhone", "()Lcom/moneyfarm/ui/CellFormItemInputPhone;", "setPhone", "(Lcom/moneyfarm/ui/CellFormItemInputPhone;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "isContinueEnabled", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsPhoneNumberFragment extends AbsMFAFragment {
    public static final int $stable = 8;
    protected ScreenMfaPhoneNumberBinding binding;
    private final String infoBarLabel;
    protected CellFormItemInputPhone phone;
    private final String phoneNumberLabel;
    private final boolean skipAlertEnabled = true;

    /* renamed from: getHeaderDescription-JxLJQgU, reason: not valid java name */
    public abstract String getHeaderDescription();

    /* renamed from: getHeaderTitle-JxLJQgU, reason: not valid java name */
    public abstract String getHeaderTitle();

    /* renamed from: getHelpMarkdown-JxLJQgU, reason: not valid java name */
    public abstract String getHelpMarkdown();

    /* renamed from: getSkipAlertCtaCancel-JxLJQgU, reason: not valid java name */
    public abstract String getSkipAlertCtaCancel();

    /* renamed from: getSkipAlertCtaConfirm-JxLJQgU, reason: not valid java name */
    public abstract String getSkipAlertCtaConfirm();

    /* renamed from: getSkipAlertDescription-JxLJQgU, reason: not valid java name */
    public abstract String getSkipAlertDescription();

    /* renamed from: getSkipAlertTitle-JxLJQgU, reason: not valid java name */
    public abstract String getSkipAlertTitle();

    /* renamed from: getInfoBarLabel-2ABpdfo, reason: not valid java name and from getter */
    public String getInfoBarLabel() {
        return this.infoBarLabel;
    }

    /* renamed from: getPhoneNumberLabel-2ABpdfo, reason: not valid java name and from getter */
    public String getPhoneNumberLabel() {
        return this.phoneNumberLabel;
    }

    public boolean getSkipAlertEnabled() {
        return this.skipAlertEnabled;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ScreenMfaPhoneNumberBinding getBinding() {
        ScreenMfaPhoneNumberBinding screenMfaPhoneNumberBinding = this.binding;
        if (screenMfaPhoneNumberBinding != null) {
            return screenMfaPhoneNumberBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    protected final void setBinding(ScreenMfaPhoneNumberBinding screenMfaPhoneNumberBinding) {
        Intrinsics.checkNotNullParameter(screenMfaPhoneNumberBinding, "<set-?>");
        this.binding = screenMfaPhoneNumberBinding;
    }

    protected final CellFormItemInputPhone getPhone() {
        CellFormItemInputPhone cellFormItemInputPhone = this.phone;
        if (cellFormItemInputPhone != null) {
            return cellFormItemInputPhone;
        }
        Intrinsics.throwUninitializedPropertyAccessException(HintConstants.AUTOFILL_HINT_PHONE);
        return null;
    }

    protected final void setPhone(CellFormItemInputPhone cellFormItemInputPhone) {
        Intrinsics.checkNotNullParameter(cellFormItemInputPhone, "<set-?>");
        this.phone = cellFormItemInputPhone;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenMfaPhoneNumberBinding inflate = ScreenMfaPhoneNumberBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        InfoBar infoBar = getBinding().mfaInfoBar;
        Intrinsics.checkNotNull(infoBar);
        InfoBar infoBar2 = infoBar;
        String infoBarLabel = getInfoBarLabel();
        if (infoBarLabel != null) {
            (infoBarLabel != null ? MfSSmithersKey.m12702boximpl(infoBarLabel) : null).m12710unboximpl();
            infoBar.setText(MfS.INSTANCE.m12700smithersCeaDx_A(getInfoBarLabel(), new MfSParam[0]));
            infoBar.setStyle(InfoBar.Style.DEFAULT);
            z = true;
        } else {
            z = false;
        }
        infoBar2.setVisibility(z ? 0 : 8);
        HeaderSimpleMarkdown headerSimpleMarkdown = getBinding().mfaHeader;
        HeaderBaseMarkdown.setTitle$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getHeaderTitle(), new MfSParam[0]), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown, MfS.INSTANCE.m12700smithersCeaDx_A(getHeaderDescription(), new MfSParam[0]), 0, Integer.valueOf(R.color.TextParagraphLight), 2, null);
        HeaderBaseMarkdown.setPaddingRes$default(headerSimpleMarkdown, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), null, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin16), 2, null);
        FrameLayout frameLayout = getBinding().mfaPhoneNumberContainer;
        final Context context = frameLayout.getContext();
        setPhone(new CellFormItemInputPhone(context) { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment$onCreateView$3$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNull(context);
            }

            @Override // com.moneyfarm.ui.CellFormItemInputPhone
            /* renamed from: onGetFragment */
            public Fragment get$fragment() {
                return AbsPhoneNumberFragment.this;
            }
        });
        frameLayout.removeAllViews();
        frameLayout.addView(getPhone());
        CellFormItemInputPhone phone = getPhone();
        phone.collapseTopIfEmpty(true);
        CellFormItemInputPhone cellFormItemInputPhone = phone;
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputPhone, true, false, false, 6, null);
        CellFormItem.setPaddingRes$default(cellFormItemInputPhone, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin0), null, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin0), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin0), 2, null);
        phone.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(getPhoneNumberLabel(), new MfSParam[0]));
        phone.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreateView$lambda$6$lambda$5$lambda$3;
                onCreateView$lambda$6$lambda$5$lambda$3 = AbsPhoneNumberFragment.onCreateView$lambda$6$lambda$5$lambda$3(AbsPhoneNumberFragment.this, (Editable) obj);
                return onCreateView$lambda$6$lambda$5$lambda$3;
            }
        });
        String phoneNumber = getMVM().getPhoneNumber();
        if (phoneNumber == null) {
            phoneNumber = "";
        }
        List split$default = StringsKt.split$default((CharSequence) phoneNumber, new String[]{StringUtils.SPACE}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt.getOrNull(split$default, 0);
        if (str == null) {
            str = "";
        }
        phone.setPrefixText(str);
        String str2 = (String) CollectionsKt.getOrNull(split$default, 1);
        phone.setNumberText(str2 != null ? str2 : "");
        MarkdownView markdownView = getBinding().mfaNotification;
        markdownView.setTextStyle(Integer.valueOf(R.style.Body2));
        MarkdownView.setText$default(markdownView, MfS.INSTANCE.m12700smithersCeaDx_A(getHelpMarkdown(), new MfSParam[0]), null, null, 6, null);
        ButtonSimple buttonSimple = getBinding().mfaPhoneNumberSkip;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(getCtaSecondaryLabel(), new MfSParam[0]), false, 2, null);
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsPhoneNumberFragment.onCreateView$lambda$13$lambda$12(AbsPhoneNumberFragment.this, view);
            }
        });
        checkContinue();
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$6$lambda$5$lambda$3(AbsPhoneNumberFragment absPhoneNumberFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        absPhoneNumberFragment.getMVM().setPhoneNumber(absPhoneNumberFragment.getPhone().getText().toString());
        absPhoneNumberFragment.checkContinue();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$13$lambda$12(final AbsPhoneNumberFragment absPhoneNumberFragment, View view) {
        CommonUtils.INSTANCE.closeKeyboard(view);
        if (absPhoneNumberFragment.getSkipAlertEnabled()) {
            final BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
            AbsPhoneNumberFragment absPhoneNumberFragment2 = absPhoneNumberFragment;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BottomSheetWrapContentContent bottomSheetWrapContentContent = new BottomSheetWrapContentContent(context, null, 0, 6, null);
            BottomSheetWrapContentContent.setUniconsIconWithRoundBG$default(bottomSheetWrapContentContent, HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null);
            bottomSheetWrapContentContent.setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(absPhoneNumberFragment.getSkipAlertTitle(), new MfSParam[0]));
            bottomSheetWrapContentContent.setText(MfS.INSTANCE.m12700smithersCeaDx_A(absPhoneNumberFragment.getSkipAlertDescription(), new MfSParam[0]));
            bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(absPhoneNumberFragment.getSkipAlertCtaConfirm(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AbsPhoneNumberFragment.onCreateView$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(BottomSheetWrapContentDialog.this, absPhoneNumberFragment, view2);
                }
            });
            bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(absPhoneNumberFragment.getSkipAlertCtaCancel(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BottomSheetWrapContentDialog.this.dismiss();
                }
            });
            Unit unit = Unit.INSTANCE;
            bottomSheetWrapContentDialog.show(absPhoneNumberFragment2, bottomSheetWrapContentContent);
            return;
        }
        absPhoneNumberFragment.getCtaSecondaryCallback().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, AbsPhoneNumberFragment absPhoneNumberFragment, View view) {
        bottomSheetWrapContentDialog.dismiss();
        absPhoneNumberFragment.getCtaSecondaryCallback().invoke();
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    protected boolean isContinueEnabled() {
        return MfStringUtils.INSTANCE.isValidPhoneNumber(getPhone().getNumberText().toString());
    }
}
