package com.moneyfarm.sections.instrument.corporateactions;

import android.content.Context;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.permissions.PermissionRequestResult;
import com.moneyfarm.composeext.permissions.PermissionsRequester;
import com.moneyfarm.core.utils.PermissionUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateActionDetailsMainScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$2$1$1", f = "CorporateActionDetailsMainScreen.kt", i = {}, l = {MenuKt.OutTransitionDuration}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $fileName;
    final /* synthetic */ PermissionsRequester $permissionsRequester;
    final /* synthetic */ String $url;
    final /* synthetic */ CorporateActionDetailsMainViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$2$1$1(PermissionsRequester permissionsRequester, CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, String str, String str2, Context context, Continuation<? super CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$2$1$1> continuation) {
        super(2, continuation);
        this.$permissionsRequester = permissionsRequester;
        this.$viewModel = corporateActionDetailsMainViewModel;
        this.$url = str;
        this.$fileName = str2;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$2$1$1(this.$permissionsRequester, this.$viewModel, this.$url, this.$fileName, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CorporateActionDetailsMainScreenKt$CorporateActionDetailsMainScreen$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$permissionsRequester.requestPermissions(CollectionsKt.listOf("android.permission.WRITE_EXTERNAL_STORAGE"), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (Intrinsics.areEqual((PermissionRequestResult) ((Map) obj).get("android.permission.WRITE_EXTERNAL_STORAGE"), PermissionRequestResult.Granted.INSTANCE)) {
            this.$viewModel.downloadNarrativeFile(this.$url, this.$fileName);
        } else {
            PermissionUtils.INSTANCE.showRationaleForWriteExternalStorage(this.$context);
        }
        return Unit.INSTANCE;
    }
}
