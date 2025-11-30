package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMOTP.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0003J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0003J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0003J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOTP;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "initValidator", "Lkotlin/Function0;", "", "onClearStorage", "", "getOTP", "setOTP", "value", "setPassword", "getEmail", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMOTP extends VMComponent {
    public static final int $stable = 8;
    private final UserDataSource userDataSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMOTP(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, UserDataSource userDataSource) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
        setValidator(initValidator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMOTP vmotp) {
        return !StringsKt.isBlank(vmotp.getOTP());
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMOTP$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMOTP.initValidator$lambda$0(VMOTP.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey("otp"), null);
        getManager().setValue(getKey("password"), null);
    }

    public final String getOTP() {
        Object value = getManager().getValue(getKey("otp"));
        String str = value instanceof String ? (String) value : null;
        return str == null ? "" : str;
    }

    public final void setOTP(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("otp"), value);
    }

    public final void setPassword(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getManager().setValue(getKey("password"), value);
    }

    public final String getEmail() {
        UserEntity.Contacts contacts;
        UserEntity cachedUserEntity = this.userDataSource.getCachedUserEntity();
        if (cachedUserEntity == null || (contacts = cachedUserEntity.getContacts()) == null) {
            return null;
        }
        return contacts.getEmail();
    }
}
