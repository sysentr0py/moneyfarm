package com.moneyfarm.sections.transferisa.composables;

import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.permissions.PermissionRequestResult;
import com.moneyfarm.composeext.permissions.PermissionsRequester;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.sections.transferisa.TransferIsaViewModel;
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
/* compiled from: TransferIsaScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$3$1$1$1", f = "TransferIsaScreen.kt", i = {0}, l = {397}, m = "invokeSuspend", n = {"permission"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentActivity $activity;
    final /* synthetic */ PermissionsRequester $permissionsRequester;
    final /* synthetic */ TransferIsaViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$3$1$1$1(PermissionsRequester permissionsRequester, TransferIsaViewModel transferIsaViewModel, ComponentActivity componentActivity, Continuation<? super TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$3$1$1$1> continuation) {
        super(2, continuation);
        this.$permissionsRequester = permissionsRequester;
        this.$viewModel = transferIsaViewModel;
        this.$activity = componentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$3$1$1$1(this.$permissionsRequester, this.$viewModel, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = "android.permission.WRITE_EXTERNAL_STORAGE";
            this.label = 1;
            obj = this.$permissionsRequester.requestPermissions(CollectionsKt.listOf("android.permission.WRITE_EXTERNAL_STORAGE"), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = "android.permission.WRITE_EXTERNAL_STORAGE";
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (Intrinsics.areEqual(((Map) obj).get(str), PermissionRequestResult.Granted.INSTANCE)) {
            this.$viewModel.onDownloadDocument(this.$activity);
        } else {
            PermissionUtils.INSTANCE.showRationaleForWriteExternalStorage(this.$activity);
        }
        return Unit.INSTANCE;
    }
}
