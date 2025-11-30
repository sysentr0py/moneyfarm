package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardAction;
import com.salesforce.marketingcloud.UrlHandler;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: ActionInvoker.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001RK\u0010\u0002\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00030\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/ActionInvoker;", "", "mInvokeAction", "Lkotlin/Function1;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "", "Lkotlin/ParameterName;", "name", UrlHandler.ACTION, "getMInvokeAction", "()Lkotlin/jvm/functions/Function1;", "setMInvokeAction", "(Lkotlin/jvm/functions/Function1;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface ActionInvoker {
    Function1<Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> getMInvokeAction();

    void setMInvokeAction(Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> function1);
}
